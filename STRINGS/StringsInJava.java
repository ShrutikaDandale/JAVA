import java.util.Scanner;

public class StringsInJava {
    public static void main(String[] args) {
        // try (Scanner sc = new Scanner(System.in)) {
        // String name = sc.nextLine();
        // System.out.println("your name is " + name);
        // }

        // CONATENATION
        String firstName = "Shrutika";
        String lastName = "Dandale";
        String fullName = firstName + " "
                + lastName;
        System.out.println(fullName.length());
        System.out.println(fullName);

        // charAt
        for (int i = 0; i < fullName.length(); i++) {
            System.out.println(fullName.charAt(i));

        }
    }

}
