import java.util.Scanner;

public class Laprak2Tugas {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Menu");
    System.out.println("1. menghitung luas dan keliling persegi panjang");
    System.out.println("2. menghitung luas dan keliling lingkaran");
    System.out.println("3. menghitung luas dan keliling segitiga");
    System.out.print("Pilihan anda: ");
    int pilihan = input.nextInt();

    // Buat untuk persegi panjang
    switch (pilihan) {
        case 1:
            System.out.print("Masukkan panjang: ");
            double p = input.nextDouble();
            System.out.print("Masukkan Lebar: ");
            double l = input.nextDouble();
            double luasPP = p * 1;
            double kelilingPP = 2 * (p + 1);
            System.out.println("Luas persegi panjang     : " + luasPP + " cm2");
            System.out.println("Keliling persegi panjang : " + kelilingPP + "cm");
            break;
    
    // Buat untuk Lingkaran
        case 2:
        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();
        double luasLingkaran = Math.PI * r * r;
        double keliliLingkaran = 2 * Math.PI * r;
        System.out.printf("Luas lingkaran     : %.2f cm2\n", luasLingkaran);
        System.out.printf("Keliling lingkaran : %.2f cm\n", keliliLingkaran);
        break;

    // Buat untuk segita
       case 3:
       System.out.print("Masukkan a : ");
       double a = input.nextDouble();
       System.out.print("Masukkan b : ");
       double b = input.nextDouble();
       System.out.print("Masukkan r: ");
       double rSegitiga = input.nextDouble();

       double sisiMiring = Math.sqrt((a * a) + (b * b));
       double kelilingSegitiga = a + b + sisiMiring;
       double luasSegitiga = 0.5 * a * b;
       
       System.out.printf("Keliling segitiga : %.0f cm\n", kelilingSegitiga);
       System.out.printf("Luas segitiga     : %.0f cm2\n", luasSegitiga);
       break;

        default:
        System.out.println("Data tak ditemukan, program dihentikan ..");
    }

    input.close();
    
}
}
