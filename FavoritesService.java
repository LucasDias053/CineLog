import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// Guarda apenas os IDs dos filmes favoritos.
// O Set nao aceita repetidos e o LinkedHashSet mantem a ordem de insercao.
public class FavoritesService {

    private Set<Long> favoritos = new LinkedHashSet<>();
    private MovieRepository repository;

    public FavoritesService(MovieRepository repository) {
        this.repository = repository;
    }

    public boolean filmeExiste(Long id) {
        return repository.existe(id);
    }

    public boolean jaEhFavorito(Long id) {
        return favoritos.contains(id);
    }

    public void adicionar(Long id) {
        favoritos.add(id);
    }

    // Retorna true se o ID estava na lista
    public boolean remover(Long id) {
        return favoritos.remove(id);
    }

    // Monta a lista de filmes a partir dos IDs favoritos
    public List<Movie> listarFavoritos() {
        List<Movie> lista = new ArrayList<>();
        for (Long id : favoritos) {
            lista.add(repository.buscarPorId(id));
        }
        return lista;
    }
}
