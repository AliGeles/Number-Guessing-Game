import java.util.Random;
import java.util.Scanner;

/**
 * Basit bir sayı tahmin oyunu.
 * Program 1 ile 100 arasında rastgele bir sayı seçer
 * ve kullanıcı doğru tahmin edene kadar ipuçları verir.
 */
public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int target = random.nextInt(100) + 1; // 1-100 arası sayı
        int guess = 0;
        int attempts = 0;

        System.out.println("=== Sayı Tahmin Oyununa Hoş Geldiniz! ===");
        System.out.println("1 ile 100 arasında bir sayı tuttum. Tahmin etmeye çalış!");

        while (guess != target) {
            System.out.print("Tahmininiz: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < target) {
                System.out.println("Daha büyük bir sayı deneyin.");
            } else if (guess > target) {
                System.out.println("Daha küçük bir sayı deneyin.");
            } else {
                System.out.println("Tebrikler! Doğru tahmin!");
                System.out.println("Toplam deneme: " + attempts);
            }
        }

        scanner.close();
    }
}
