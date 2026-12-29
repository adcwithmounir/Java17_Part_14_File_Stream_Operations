import java.io.File;
import java.nio.file.*;

public class MovieFinder {
    public static void main(String[] args) throws Exception {
        Path movie = Path.of("library", "movies", "dune.mp4");
        System.out.println(movie);
        System.out.println("Absolute: " + movie.isAbsolute());
        System.out.println("Exists: " + Files.exists(movie));

        File old = movie.toFile();
        System.out.println(old.getName() + ": " + old.exists());

        old.getParentFile().mkdirs();
        old.createNewFile();
        System.out.println("Now: " + Files.exists(movie));

        Path road = Path.of("library/movies/../movies/./dune.mp4");
        System.out.println("By the other road: " + Files.exists(road));
        System.out.println("Equal: " + road.equals(movie));

        Files.delete(movie);
        Files.delete(Path.of("library", "movies"));
        Files.delete(Path.of("library"));
    }
}
