import java.util.Scanner;

public class RekapPenjualanCafeNoAbsen {

    static Scanner sc = new Scanner(System.in);
    static String[] menu = {"Kopi", "Teh", "Es Kelapa Muda", "Roti Bakar", "Gorengan"};
    static int[][] penjualan = new int[5][7]; 
    // 5 menu × 7 hari

    // Fungsi input data
    static void inputData() {
        System.out.println("=== Input Data Penjualan ===");
        for (int i = 0; i < 5; i++) {
            System.out.println("Menu: " + menu[i]);
            for (int j = 0; j < 7; j++) {
                System.out.print("Hari ke-" + (j + 1) + " : ");
                penjualan[i][j] = sc.nextInt();
            }
            System.out.println();
        }
    }

    // Fungsi menampilkan data tabel
    static void tampilData() {
        System.out.println("\n=== Tabel Penjualan ===");
        System.out.print("Menu\t\t");
        for (int h = 1; h <= 7; h++) {
            System.out.print("H" + h + "\t");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print(menu[i] + "\t");
            if (menu[i].length() < 8) System.out.print("\t");

            for (int j = 0; j < 7; j++) {
                System.out.print(penjualan[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Fungsi mencari menu dengan total tertinggi
    static void menuTertinggi() {
        int maxTotal = 0;
        int idxMax = 0;

        for (int i = 0; i < 5; i++) {
            int total = 0;
            for (int j = 0; j < 7; j++) {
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

    // Fungsi rata-rata
    static void rataRataMenu() {
        System.out.println("\nRata-rata penjualan setiap menu:");
        for (int i = 0; i < 5; i++) {
            int total = 0;
            for (int j = 0; j < 7; j++) {
                total += penjualan[i][j];
            }
            double rata = (double) total / 7;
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
