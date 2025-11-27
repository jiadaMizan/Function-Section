import java.util.Scanner;

public class Kubus16 {

    double sisi;

    public Kubus16(double s) {
        sisi = s;
    }

    double hitungVolume() {
        return sisi * sisi * sisi;
    }

    double hitungLuasPermukaan() {
        return 6 * sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        double s = input.nextDouble();

        Kubus16 k = new Kubus16(s);

        System.out.println("Volume Kubus      : " + k.hitungVolume());
        System.out.println("Luas Permukaan    : " + k.hitungLuasPermukaan());
    }
}
