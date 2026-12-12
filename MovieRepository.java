import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Guarda os filmes em um HashMap e faz o CRUD.
// Essa classe nao le nem mostra nada no console.
public class MovieRepository {

    private HashMap<Long, Movie> filmes = new HashMap<>();
    private long nextId = 1L;

    // Cadastra o filme e gera o ID automatico
    public void salvar(Movie movie) {
        movie.setId(nextId);
        filmes.put(nextId, movie);
        nextId++;
    }

    // Retorna o filme ou null se nao existir
    public Movie buscarPorId(Long id) {
        return filmes.get(id);
    }

    public boolean existe(Long id) {
        return filmes.containsKey(id);
    }

    // Retorna os filmes em ordem de ID (1, 2, 3...)
    public List<Movie> listarTodos() {
        List<Movie> lista = new ArrayList<>();
        for (long id = 1; id < nextId; id++) {
            Movie movie = filmes.get(id);
            if (movie != null) {
                lista.add(movie);
            }
        }
        return lista;
    }

    public void remover(Long id) {
        filmes.remove(id);
    }
}
