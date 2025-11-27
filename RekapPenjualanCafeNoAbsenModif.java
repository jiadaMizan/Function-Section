import java.util.Scanner;

public class RekapPenjualanCafeNoAbsenModif {

    static Scanner sc = new Scanner(System.in);

    static String[] menu;         // akan dibuat sesuai input
    static int[][] penjualan;     // ukuran dinamis sesuai input

    // Fungsi input jumlah menu & hari + data penjualan
    static void inputData() {

        System.out.print("Masukkan jumlah menu: ");
        int jmlMenu = sc.nextInt();
        sc.nextLine(); // buang enter

        System.out.print("Masukkan jumlah hari penjualan: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        // Inisialisasi array sesuai input
        menu = new String[jmlMenu];
        penjualan = new int[jmlMenu][jmlHari];

        System.out.println("\n=== Input Data Penjualan ===");

        for (int i = 0; i < jmlMenu; i++) {
            System.out.print("Nama menu ke-" + (i + 1) + " : ");
            menu[i] = sc.nextLine();

            for (int j = 0; j < jmlHari; j++) {
                System.out.print(menu[i] + " - Hari ke-" + (j + 1) + ": ");
                penjualan[i][j] = sc.nextInt();
            }
            sc.nextLine(); // buang enter
            System.out.println();
        }
    }

    // Fungsi tampil data tabel
    static void tampilData() {
        System.out.println("\n=== Tabel Penjualan ===");

        System.out.print("Menu\t\t");
        for (int h = 1; h <= penjualan[0].length; h++) {
            System.out.print("H" + h + "\t");
        }
        System.out.println();

        for (int i = 0; i < menu.length; i++) {
            System.out.print(menu[i] + "\t");

            if (menu[i].length() < 8) System.out.print("\t");

            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.print(penjualan[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Fungsi menu dengan total penjualan tertinggi
    static void menuTertinggi() {
        int maxTotal = -1;
        int idxMax = 0;

        for (int i = 0; i < menu.length; i++) {
            int total = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                total += penjualan[i][j];
            }

            if (total > maxTotal) {
                maxTotal = total;
                idxMax = i;
            }
        }

        System.out.println("\nMenu dengan penjualan tertinggi:");
        System.out.println(menu[idxMax] + " dengan total " + maxTotal);
    }

    // Fungsi rata-rata tiap menu
    static void rataRataMenu() {
        System.out.println("\nRata-rata penjualan setiap menu:");
        for (int i = 0; i < menu.length; i++) {
            int total = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                total += penjualan[i][j];
            }

            double rata = (double) total / penjualan[i].length;
            System.out.println(menu[i] + " : " + rata);
        }
    }

    // MAIN
    public static void main(String[] args) {

        inputData();
        tampilData();
        menuTertinggi();
        rataRataMenu();

    }
}
