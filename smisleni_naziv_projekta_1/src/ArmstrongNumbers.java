import java.util.Scanner;

public class ArmstrongNumbers {

        public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int limit = scanner.nextInt();   // reads an integer from user

        System.out.println("You entered: " + limit);

        scanner.close();

        //int limit = 20000; // gornja granica

       // Validacija limita
        if (limit < 1) {
            System.out.println("Limit mora biti veći od nule.");
            return; // prekid programa
        }

        // Ispis Armstrongovih brojeva
        System.out.println("Armstrongovi brojevi do " + limit + ":");
        for (int i = 1; i <= limit; i++) {
            if (ArmstrongNumbersCheck.isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }
}