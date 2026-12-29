import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class Downloads {
    static void show(Path folder) throws IOException {
        try (Stream<Path> files = Files.list(folder)) {
            files.sorted().forEach(System.out::println);
        }
    }

    public static void main(String[] args) throws IOException {
        Path inbox = Path.of("downloads");
        Path movies = inbox.resolve("movies");
        Files.createDirectories(movies);

        Path file = inbox.resolve("dune.tmp");
        if (Files.notExists(file)) Files.createFile(file);
        show(inbox);

        Path target = movies.resolve("dune.mp4");
        Files.move(file, target, StandardCopyOption.REPLACE_EXISTING);
        Path backup = target.resolveSibling("dune-copy.mp4");
        Files.copy(target, backup, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Difference: " + Files.mismatch(target, backup));
        show(movies);

        Files.delete(backup);
        Files.delete(target);
        Files.delete(movies);
        Files.delete(inbox);
        System.out.println("Deleted again: " + Files.deleteIfExists(inbox));
    }
}
