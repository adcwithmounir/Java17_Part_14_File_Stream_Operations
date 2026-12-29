import java.io.*;
import static java.nio.charset.StandardCharsets.UTF_8;

public class Subtitle {
    public static void main(String[] args) throws IOException {
        try (var out = new FileWriter("subtitle.txt", UTF_8)) {
            out.write("Un café, Léon?");
        }

        int bytes = 0;
        try (var in = new FileInputStream("subtitle.txt")) {
            while (in.read() != -1) bytes++;
        }
        System.out.println("Bytes: " + bytes);

        int letters = 0;
        try (var in = new FileReader("subtitle.txt", UTF_8)) {
            while (in.read() != -1) letters++;
        }
        System.out.println("Characters: " + letters);

        try (var in = new FileInputStream("subtitle.txt")) {
            int b;
            while ((b = in.read()) != -1) System.out.print((char) b);
        }
        System.out.println();

        try (var reader = new BufferedReader(new FileReader("subtitle.txt", UTF_8))) {
            System.out.println(reader.readLine());
        }
        new File("subtitle.txt").delete();
    }
}
