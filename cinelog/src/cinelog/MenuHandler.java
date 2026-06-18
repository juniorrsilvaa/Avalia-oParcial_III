package cinelog;

import java.util.List;
import java.util.Scanner;

public class MenuHandler {

    private final Scanner scanner;
    private final MovieRepository repository;
    private final FavoritesService favoritesService;

    public MenuHandler(MovieRepository repository, FavoritesService favoritesService) {
        this.scanner          = new Scanner(System.in);
        this.repository       = repository;
        this.favoritesService = favoritesService;
    }


    // loop principal
    public void iniciar() {
        exibirBoasVindas();

        while (true) {
            exibirMenu();
            String opcao = lerLinha("Escolha uma opção").trim();

            switch (opcao) {
                case "1" -> cadastrarFilme();
                case "2" -> listarTodos();
                case "3" -> buscarPorId();
                case "4" -> editarFilme();
                case "5" -> removerFilme();
                case "6" -> verFavoritos();
                case "7" -> adicionarFavoritos();
                case "8" -> removerDosFavoritos();
                case "0" -> {
                    exibirEncerramento();
                    return;
                }
                default  -> aviso("Opção inválida. Tente novamente.");
            }
        }
    }


    // menu
    private void exibirBoasVindas() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║                 CineLog                  ║");
        System.out.println("║       Seu catálogo pessoal de filme      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
    }

    private void exibirMenu() {
        System.out.println();
        System.out.println("+------------ MENU PRINCIPAL -------------+");
        System.out.println("  [1] Cadastrar filme");
        System.out.println("  [2] Listar todos os filmes");
        System.out.println("  [3] Buscar filme por ID");
        System.out.println("  [4] Editar filme");
        System.out.println("  [5] Remover filme");
        System.out.println("+--------------- FAVORITOS ---------------+");
        System.out.println("  [6] Ver favoritos");
        System.out.println("  [7] Adicionar favorito(s)");
        System.out.println("  [8] Remover dos favoritos");;
        System.out.println("  [0] Sair");
        System.out.println("+-----------------------------------------+");
    }

    private void exibirEncerramento() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║                Até logo!                 ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }


    // cadastrar
    private void cadastrarFilme() {
        cabecalho("CADASTRAR FILME");

        String titulo = lerCampoObrigatorio("Título");
        if (titulo == null) return;

        String diretor = lerCampoObrigatorio("Diretor");
        if (diretor == null) return;

        Integer ano = lerInteiro("Ano de lançamento", 1888, 2100);
        if (ano == null) return;

        String genero = lerCampoObrigatorio("Gênero");
        if (genero == null) return;

        Double nota = lerDouble("Nota (0.0 a 10.0)", 0.0, 10.0);
        if (nota == null) return;

        Movie movie = repository.cadastrar(titulo, diretor, ano, genero, nota);
        sucesso("Filme cadastrado com sucesso! ID gerado: " + movie.getId());
        System.out.println(movie);
    }


    // listar todos
    private void listarTodos() {
        cabecalho("TODOS OS FILMES");
        List<Movie> lista = repository.listarTodos();

        if (lista.isEmpty()) {
            aviso("Nenhum filme cadastrado.");
            return;
        }

        System.out.printf("  Total: %d filme(s)%n", lista.size());
        lista.forEach(System.out::println);
    }



    // buscar por ID
    private void buscarPorId() {
        cabecalho("BUSCAR FILME POR ID");
        Long id = lerId();
        if (id == null) return;

        Movie movie = repository.buscarPorId(id);
        if (movie == null) {
            aviso("Filme com ID " + id + " não encontrado.");
        } else {
            System.out.println(movie);
        }
    }


    // editar


    private void editarFilme() {
        cabecalho("EDITAR FILME");
        Long id = lerId();
        if (id == null) return;

        Movie atual = repository.buscarPorId(id);
        if (atual == null) {
            aviso("Filme com ID " + id + " não encontrado.");
            return;
        }

        System.out.println("\nFilme atual:");
        System.out.println(atual);
        System.out.println("\n  (Deixe em branco e pressione Enter para manter o valor atual)");

        String titulo  = lerLinha("Novo título [" + atual.getTitulo() + "]");
        String diretor = lerLinha("Novo diretor [" + atual.getDiretor() + "]");

        Integer ano = null;
        String anoRaw = lerLinha("Novo ano [" + atual.getAnoDeLancamento() + "]").trim();
        if (!anoRaw.isEmpty()) {
            ano = parsearInteiro(anoRaw, 1888, 2100);
            if (ano == null) {
                aviso("Ano inválido — mantendo o valor atual.");
            }
        }

        String genero = lerLinha("Novo gênero [" + atual.getGenero() + "]");

        Double nota = null;
        String notaRaw = lerLinha("Nova nota [" + atual.getNota() + "]").trim();
        if (!notaRaw.isEmpty()) {
            nota = parsearDouble(notaRaw, 0.0, 10.0);
            if (nota == null) {
                aviso("Nota inválida — mantendo o valor atual.");
            }
        }

        repository.editar(id,
                titulo.trim().isEmpty()  ? null : titulo.trim(),
                diretor.trim().isEmpty() ? null : diretor.trim(),
                ano,
                genero.trim().isEmpty()  ? null : genero.trim(),
                nota);

        sucesso("Filme atualizado com sucesso!");
        System.out.println(repository.buscarPorId(id));
    }



    // remover
    private void removerFilme() {
        cabecalho("REMOVER FILME");
        Long id = lerId();
        if (id == null) return;

        Movie movie = repository.buscarPorId(id);
        if (movie == null) {
            aviso("Filme com ID " + id + " não encontrado.");
            return;
        }

        System.out.println("\nFilme a ser removido:");
        System.out.println(movie);

        String confirmacao = lerLinha("\nDeseja realmente remover este filme? [S/N]").trim();
        if (confirmacao.equalsIgnoreCase("S")) {
            favoritesService.removerSePresente(id);
            repository.remover(id);
            sucesso("Filme removido com sucesso.");
        } else {
            aviso("Operação cancelada.");
        }
    }



    // ver favoritos
    private void verFavoritos() {
        cabecalho("FAVORITOS");

        if (favoritesService.estaVazio()) {
            aviso("Nenhum favorito adicionado ainda.");
            return;
        }

        List<Movie> lista = favoritesService.listar();
        System.out.printf("  Total: %d favorito(s)%n", lista.size());
        lista.forEach(System.out::println);
    }



    // adicionar favoritos
    private void adicionarFavoritos() {
        cabecalho("ADICIONAR FAVORITO(S)");
        System.out.println("  Informe um ou mais IDs separados por vírgula. Ex: 1, 3, 7");

        String entrada = lerLinha("IDs").trim();
        if (entrada.isEmpty()) {
            aviso("Nenhum ID informado.");
            return;
        }

        FavoritesService.AddResult result = favoritesService.adicionar(entrada);

        if (!result.adicionados.isEmpty())
            sucesso("Adicionado(s) aos favoritos: " + result.adicionados);

        if (!result.duplicados.isEmpty())
            aviso("Já estava(m) nos favoritos: " + result.duplicados);

        if (!result.invalidos.isEmpty())
            erro("ID(s) inválido(s) ou inexistente(s): " + result.invalidos);
    }



    // remover dos favoritos
    private void removerDosFavoritos() {
        cabecalho("REMOVER DOS FAVORITOS");
        Long id = lerId();
        if (id == null) return;

        boolean removido = favoritesService.remover(id);
        if (removido) {
            sucesso("Filme " + id + " removido dos favoritos.");
        } else {
            aviso("Filme " + id + " não estava na lista de favoritos.");
        }
    }



    // helpers de leitura
    private String lerLinha(String rotulo) {
        System.out.print("  " + rotulo + ": ");
        return scanner.nextLine();
    }

    // lê um campo obrigatório; retorna null e exibe aviso se vazio.
    private String lerCampoObrigatorio(String rotulo) {
        String valor = lerLinha(rotulo).trim();
        if (valor.isEmpty()) {
            aviso("O campo \"" + rotulo + "\" é obrigatório.");
            return null;
        }
        return valor;
    }

    private Long lerId() {
        String raw = lerLinha("ID").trim();
        try {
            long id = Long.parseLong(raw);
            if (id <= 0) { aviso("ID deve ser um número positivo."); return null; }
            return id;
        } catch (NumberFormatException e) {
            aviso("ID inválido: \"" + raw + "\". Informe um número inteiro.");
            return null;
        }
    }

    private Integer lerInteiro(String rotulo, int min, int max) {
        String raw = lerLinha(rotulo).trim();
        Integer valor = parsearInteiro(raw, min, max);
        if (valor == null) aviso("Valor inválido para \"" + rotulo + "\". Esperado entre " + min + " e " + max + ".");
        return valor;
    }

    private Double lerDouble(String rotulo, double min, double max) {
        String raw = lerLinha(rotulo).trim();
        Double valor = parsearDouble(raw, min, max);
        if (valor == null) aviso("Valor inválido para \"" + rotulo + "\". Esperado entre " + min + " e " + max + ".");
        return valor;
    }

    private Integer parsearInteiro(String raw, int min, int max) {
        try {
            int valor = Integer.parseInt(raw);
            if (valor < min || valor > max) return null;
            return valor;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Double parsearDouble(String raw, double min, double max) {
        try {
            double valor = Double.parseDouble(raw.replace(",", "."));
            if (valor < min || valor > max) return null;
            return valor;
        } catch (NumberFormatException e) {
            return null;
        }
    }




    // formatação de mensagens
    private void cabecalho(String titulo) {
        System.out.println();
        System.out.println("  ▶ " + titulo);
        System.out.println("  " + "─".repeat(40));
    }

    private void sucesso(String msg) {
        System.out.println("\n  ✔  " + msg);
    }

    private void aviso(String msg) {
        System.out.println("\n  ⚠  " + msg);
    }

    private void erro(String msg) {
        System.out.println("\n  ✘  " + msg);
    }
}
