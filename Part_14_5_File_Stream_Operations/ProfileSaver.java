import java.io.*;
import java.util.*;

public class ProfileSaver {
    static class Profile implements Serializable {
        private static final long serialVersionUID = 1L;
        String name;
        int minutes;
        transient String password;

        Profile(String name, int minutes, String password) {
            System.out.println("Constructor");
            this.name = name;
            this.minutes = minutes;
            this.password = password;
        }

        public String toString() {
            return name + ", " + minutes + ", " + password;
        }
    }

    public static void main(String[] args) throws Exception {
        Profile neo = new Profile("Neo", 120, "matrix");
        System.out.println("Before: " + neo);

        try (var out = new ObjectOutputStream(new FileOutputStream("neo.dat"))) {
            out.writeObject(neo);
        }

        try (var in = new ObjectInputStream(new FileInputStream("neo.dat"))) {
            Profile back = (Profile) in.readObject();
            System.out.println("After: " + back);
            System.out.println("Same object: " + (back == neo));
        }

        var family = new ArrayList<Profile>();
        family.add(neo);
        family.add(new Profile("Trinity", 300, "bike"));
        try (var out = new ObjectOutputStream(new FileOutputStream("neo.dat"))) {
            out.writeObject(family);
        }
        try (var in = new ObjectInputStream(new FileInputStream("neo.dat"))) {
            System.out.println("Family: " + in.readObject());
        }
        new File("neo.dat").delete();
    }
}
