package cinelog;

public class Main {

    public static void main(String[] args) {
        MovieRepository repository    = new MovieRepository();
        FavoritesService favorites    = new FavoritesService(repository);
        MenuHandler menuHandler  = new MenuHandler(repository, favorites);

        menuHandler.iniciar();
    }
}
