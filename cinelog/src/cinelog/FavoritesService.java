package cinelog;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FavoritesService {

    private final Set<Long> favoritos = new LinkedHashSet<>();
    private final MovieRepository repository;

    public FavoritesService(MovieRepository repository) {
        this.repository = repository;
    }

    // adicionar um ou mais ids

    /**
     * Recebe uma string com IDs separados por vírgula.
     * Retorna um relatório de quais foram adicionados e quais falharam.
     */
    public AddResult adicionar(String idsRaw) {
        String[] partes = idsRaw.split(",");
        List<Long> adicionados  = new ArrayList<>();
        List<String> invalidos  = new ArrayList<>();
        List<Long> duplicados   = new ArrayList<>();

        for (String parte : partes) {
            String token = parte.trim();
            if (token.isEmpty()) continue;

            try {
                Long id = Long.parseLong(token);

                if (!repository.existe(id)) {
                    invalidos.add(token);
                } else if (favoritos.contains(id)) {
                    duplicados.add(id);
                } else {
                    favoritos.add(id);
                    adicionados.add(id);
                }
            } catch (NumberFormatException e) {
                invalidos.add(token);
            }
        }

        return new AddResult(adicionados, invalidos, duplicados);
    }

    // remover

    public boolean remover(Long id) {
        return favoritos.remove(id);
    }

    /** Chamado ao remover um filme do catálogo principal. */
    public void removerSePresente(Long id) {
        favoritos.remove(id);
    }

    // listar

    public List<Movie> listar() {
        List<Movie> lista = new ArrayList<>();
        for (Long id : favoritos) {
            Movie m = repository.buscarPorId(id);
            if (m != null) lista.add(m);
        }
        return lista;
    }

    public boolean estaVazio() {
        return favoritos.isEmpty();
    }

    // DTO interno

    public static class AddResult {
        public final List<Long>   adicionados;
        public final List<String> invalidos;
        public final List<Long>   duplicados;

        public AddResult(List<Long> adicionados, List<String> invalidos, List<Long> duplicados) {
            this.adicionados = adicionados;
            this.invalidos   = invalidos;
            this.duplicados  = duplicados;
        }
    }
}
