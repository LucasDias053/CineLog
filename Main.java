// Ponto de entrada do programa
public class Main {

    public static void main(String[] args) {
        MovieRepository repository = new MovieRepository();
        FavoritesService favoritos = new FavoritesService(repository);
        MenuHandler menu = new MenuHandler(repository, favoritos);

        menu.iniciar();
    }
}
