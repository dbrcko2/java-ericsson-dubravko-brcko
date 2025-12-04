public class ArmstrongNumbersCheck {
    // Provjera Armstrongovog broja (suma kubova znamenki)
    public static boolean isArmstrong(int number) {
        int original = number;
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;     // zadnja znamenka
            sum += digit * digit * digit; // kub znamenke
            number /= 10;                // ukloni zadnju znamenku
        }

        return sum == original;
    }
}
