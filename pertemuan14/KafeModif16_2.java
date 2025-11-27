package pertemuan14;
import java.util.Scanner;
public class KafeModif16_2 {

public static int hitungTotalHarga16(int pilihanMenu, int banyakItem, String kodePromo) {
    int[] hargaItem = {15000, 20000, 22000, 12000, 10000, 18000};

    int hargaTotal = hargaItem[pilihanMenu - 1] * banyakItem;

    if (kodePromo.equals("DISKON50")) {
        System.out.println("Kode promo valid! Diskon 50% diterapkan.");
        hargaTotal = hargaTotal / 2;
        } else if (kodePromo.equals("DISKON30")) {
            System.out.println("Kode promo valid! Diskon 30% diterapkan.");
            hargaTotal = hargaTotal - (hargaTotal * 30 / 100);
            } else {
                System.out.println("Kode promo invalid. Tidak ada diskon.");
                }

    return hargaTotal;
    }

    public static void Menu(String namaPelanggan, Boolean isMember, String kodePromo) {
    System.out.println("Selamat datang, " + namaPelanggan + "!");

    if (isMember) {
        System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
    }

    if (kodePromo.equals("DISKON50")) {
        System.out.println("Kode promo valid! Anda mendapat diskon 50%.");
        } else if (kodePromo.equals("DISKON30")) {
            System.out.println("Kode promo valid! Anda mendapat diskon 30%.");
            } else {
                System.out.println("Kode promo invalid.");
                }

    System.out.println("=====MENU RESTO KAFE=====");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappuchino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("==========================");
    System.out.println("Silahkan pilih menu yang anda inginkan.");
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int totalKeseluruhan = 0;
        String lanjut;

    do {
        Menu("Andi", true, "DISKON10");

        System.out.print("Masukkan nomor menu: ");
        int pilihanMenu = sc.nextInt();

        System.out.print("Masukkan jumlah item: ");
        int banyakItem = sc.nextInt();

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();

        int totalHarga = hitungTotalHarga16(pilihanMenu, banyakItem, kodePromo);
        totalKeseluruhan += totalHarga;

        System.out.print("Apakah ingin memesan menu lain? (y/n): ");
        sc.nextLine();
        lanjut = sc.nextLine();

    } while (lanjut.equals("y") || lanjut.equals("Y"));

    System.out.println("Total keseluruhan pesanan: Rp " + totalKeseluruhan);

        sc.close();
    }
}