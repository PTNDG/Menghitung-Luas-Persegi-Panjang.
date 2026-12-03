import java.util.Scanner;

public class LuasPersegiPanjang {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double panjang, lebar, luas;

        System.out.println("================================");
        System.out.println("  PROGRAM LUAS PERSEGI PANJANG");
        System.out.println("================================");

        System.out.print("Masukkan panjang: ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        lebar = input.nextDouble();

        if (panjang <= 0 || lebar <= 0) {
            System.out.println("Input tidak valid!");
        } else {
            luas = panjang * lebar;

            System.out.println("\n========== HASIL ==========");
            System.out.println("Panjang : " + panjang);
            System.out.println("Lebar   : " + lebar);
            System.out.println("Luas    : " + luas);
            System.out.println("===========================");
        }

        input.close();
    }
}
