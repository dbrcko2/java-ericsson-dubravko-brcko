public class ArmstrongNumbers {

    public static void main(String[] args) {
/*
        int limit = 20000; // gornja granica

        // Validacija limita
        if (limit < 1) {
            System.out.println("Limit mora biti veći od nule.");
            return; // prekid programa
        }
*/
        // Ispis Armstrongovih brojeva
        System.out.println("Armstrongovi brojevi do 9999 :");
        for (int i = 1; i <= 9999; i++) {
            if (ArmstrongNumbersCheck.isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }
}