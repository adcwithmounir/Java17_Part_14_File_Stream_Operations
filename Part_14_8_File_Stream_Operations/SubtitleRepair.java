import java.io.*;
import java.nio.file.*;
import static java.nio.charset.StandardCharsets.*;

public class SubtitleRepair {
    public static void main(String[] args) throws IOException {
        Path old = Path.of("old.srt");
        Path fixed = Path.of("fixed.srt");
        Files.writeString(old, "Où est Léon? Au café.", ISO_8859_1);
        System.out.println("Old size: " + Files.size(old));

        try {
            System.out.println(Files.readString(old));
        } catch (IOException e) {
            System.out.println("Problem: " + e);
        }

        try (var in = new InputStreamReader(new FileInputStream("old.srt"), ISO_8859_1);
        var out = new OutputStreamWriter(new FileOutputStream("fixed.srt"), UTF_8)) {
            in.transferTo(out);
        }
        System.out.println("New size: " + Files.size(fixed));
        System.out.println(Files.readString(fixed));

        String text = Files.readString(old, ISO_8859_1);
        Files.writeString(fixed, text);
        System.out.println("Same text: " + Files.readString(fixed).equals(text));
        Files.delete(old);
        Files.delete(fixed);
    }
}
