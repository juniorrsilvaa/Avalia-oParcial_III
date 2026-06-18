package cinelog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MovieRepository {

    private final HashMap<Long, Movie> catalogo = new HashMap<>();
    private long nextId = 1L;



    // cadastrar
    public Movie cadastrar(String titulo, String diretor, int ano, String genero, double nota) {
        Movie movie = new Movie(nextId++, titulo, diretor, ano, genero, nota);
        catalogo.put(movie.getId(), movie);
        return movie;
    }



    // listar
    public List<Movie> listarTodos() {
        return new ArrayList<>(catalogo.values());
    }



    // buscar por id
    public Movie buscarPorId(Long id) {
        return catalogo.get(id);
    }

    public boolean existe(Long id) {
        return catalogo.containsKey(id);
    }




    // editar
    public boolean editar(Long id, String titulo, String diretor, Integer ano, String genero, Double nota) {
        Movie movie = catalogo.get(id);
        if (movie == null) return false;

        if (titulo != null && !titulo.isBlank())   movie.setTitulo(titulo);
        if (diretor != null && !diretor.isBlank())  movie.setDiretor(diretor);
        if (ano != null)                            movie.setAnoDeLancamento(ano);
        if (genero != null && !genero.isBlank())    movie.setGenero(genero);
        if (nota != null)                           movie.setNota(nota);

        return true;
    }



    // remover

    public boolean remover(Long id) {
        return catalogo.remove(id) != null;
    }

}
