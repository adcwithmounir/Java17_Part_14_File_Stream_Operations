import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class LibrarySearch {
    static void video(String name, int size) throws IOException {
        Path p = Path.of("library", name);
        Files.createDirectories(p.getParent());
        Files.write(p, new byte[size]);
    }

    public static void main(String[] args) throws IOException {
        video("movies/dune.mp4", 900);
        video("movies/up.mp4", 80);
        video("series/dark/e1.mp4", 400);

        Path library = Path.of("library");
        try (var all = Files.walk(library)) {
            all.sorted().forEach(System.out::println);
        }

        System.out.println("Two levels:");
        try (var near = Files.walk(library, 2)) {
            near.filter(Files::isDirectory).sorted().forEach(System.out::println);
        }

        System.out.println("Big files:");
        try (var big = Files.find(library, 5,
        (p, card) -> card.isRegularFile() && card.size() > 100)) {
            big.sorted().forEach(System.out::println);
        }

        try (var all = Files.walk(library)) {
            for (Path p : all.sorted(Comparator.reverseOrder()).toList())
            Files.delete(p);
        }
        System.out.println("Still there: " + Files.exists(library));
    }
}
