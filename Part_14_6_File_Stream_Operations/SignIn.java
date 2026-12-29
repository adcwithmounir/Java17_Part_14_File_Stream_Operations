import java.io.*;

public class SignIn {
    public static void main(String[] args) throws IOException {
        Console console = System.console();
        if (console == null) System.out.println("No console here");
        else System.out.println("Console ready");

        String typed = String.join(System.lineSeparator(), "Neo", "Dune", "5");
        System.setIn(new ByteArrayInputStream(typed.getBytes()));

        var reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Your name? ");
        String name = reader.readLine();
        System.out.println("Hello " + name);

        System.out.print("What did you watch? ");
        String movie = reader.readLine();
        System.out.println();
        System.out.print("How many stars? ");
        int stars = Integer.parseInt(reader.readLine());
        System.out.printf("%n%s gives %d stars to %s%n", name, stars, movie);

        reader.close();
        try {
            reader.readLine();
        } catch (IOException e) {
            System.out.println("Problem: " + e.getMessage());
        }
    }
}
