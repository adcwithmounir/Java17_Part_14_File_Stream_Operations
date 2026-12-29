import java.io.*;
import java.nio.file.*;
import java.util.List;

public class WatchHistory {
    public static void main(String[] args) throws IOException {
        Path history = Path.of("history.txt");
        Files.write(history, List.of("Dune;5", "Up;4"));

        try (var out = new PrintWriter(new FileWriter("history.txt", true))) {
            out.println("Heat;5");
        }
        Files.write(history, List.of("Alien;3"), StandardOpenOption.APPEND);
        System.out.print(Files.readString(history));

        System.out.println("Favorites:");
        try (var lines = Files.lines(history)) {
            lines.filter(l -> l.endsWith(";5"))
            .map(l -> l.split(";")[0])
            .forEach(System.out::println);
        }
        try (var in = Files.newBufferedReader(history)) {
            System.out.println("First: " + in.readLine());
        }
        Files.delete(history);
    }
}
