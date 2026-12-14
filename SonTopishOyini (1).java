import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class SonTopishOyini {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int min = 1;
        int max = 100;
        // 1 dan 100 gacha tasodifiy son tanlash
        int yashirinSon = random.nextInt(max - min + 1) + min;
        int urinishlarSoni = 0;
        boolean topildi = false;

        System.out.println("=== SON TOPISH O'YINI ===");
        System.out.println("Kompyuter " + min + " dan " + max + " gacha bir son o'yladi. Uni topishga harakat qiling!");

        while (!topildi) {
            System.out.print("\nTaxminingizni kiriting: ");
            int taxmin;

            // Noto'g'ri ma'lumot (harf yoki belgi) kiritilishini tekshirish
            try {
                taxmin = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Xatolik: Iltimos, faqat butun son kiriting!");
                scanner.next(); // Noto'g'ri kiritilgan ma'lumotni tozalash
                continue;
            }

            // Diapazondan tashqari son kiritilishini tekshirish
            if (taxmin < min || taxmin > max) {
                System.out.println("Diqqat: Iltimos, " + min + " va " + max + " oralig'idagi son kiriting!");
                continue;
            }

            urinishlarSoni++;

            // Yo'nalish berish va tekshirish
            if (taxmin < yashirinSon) {
                System.out.println("Kattaroq son kiriting! (↑)");
            } else if (taxmin > yashirinSon) {
                System.out.println("Kichikroq son kiriting! (↓)");
            } else {
                topildi = true;
                System.out.println("\nTabriklaymiz! Siz " + yashirinSon + " sonini " + urinishlarSoni + " ta urinishda topdingiz!");
                natijaniBaholash(urinishlarSoni);
            }
        }

        scanner.close();
    }

    // O'yin natijasini urinishlar soniga qarab baholash metodi
    public static void natijaniBaholash(int urinishlar) {
        System.out.print("Baho: ");
        if (urinishlar <= 4) {
            System.out.println("A'lo! Siz haqiqiy ekstrasens yoki binar qidiruv ustasisiz! 🏆");
        } else if (urinishlar <= 7) {
            System.out.println("Yaxshi! Juda aqlli strategiya bilan topdingiz. 👍");
        } else if (urinishlar <= 10) {
            System.out.println("Qoniqarli. Yomon emas, lekin yanada tezroq topish mumkin edi. 🙂");
        } else {
            System.out.println("Kuchsiz. Keyingi safar sonlarni teng ikkiga bo'lib qidirib ko'ring! 💡");
        }
    }
}