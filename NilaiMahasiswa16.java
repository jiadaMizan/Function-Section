import java.util.Scanner;

public class NilaiMahasiswa16 {

    // a. Fungsi isianArray
    public static void isianArray(double[] nilai) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextDouble();
        }
    }

    // b. Fungsi tampilArray
    public static void tampilArray(double[] nilai) {
        System.out.println("\nDaftar Nilai Mahasiswa:");
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Mahasiswa " + (i + 1) + ": " + nilai[i]);
        }
    }

    // c. Fungsi hitTot
    public static double hitTot(double[] nilai) {
        double total = 0;
        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }
        return total;
    }

    // d. Fungsi main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Baca jumlah mahasiswa
        System.out.print("Masukkan jumlah mahasiswa (N): ");
        int N = sc.nextInt();

        // Buat array berukuran N
        double[] nilaiMhs = new double[N];

        // Panggil fungsi-fungsi
        isianArray(nilaiMhs);
        tampilArray(nilaiMhs);

        double totalNilai = hitTot(nilaiMhs);
        System.out.println("\nTotal nilai seluruh mahasiswa = " + totalNilai);
    }
}
