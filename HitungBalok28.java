import java.util.Scanner;

public class HitungBalok28 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol, lp;

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i);
            System.out.print("Masukkan panjang: ");
            p = input.nextInt();

            System.out.print("Masukkan lebar: ");
            l = input.nextInt();

            System.out.print("Masukkan tinggi: ");
            t = input.nextInt();

            L = hitungLuas(p, l);
            vol = hitungVolume(t, p, l);
            lp = hitungLuasPermukaanBalok(p, l, t);

            System.out.println("Luas Persegi Panjang (alas):" + L);
            System.out.println("Luas Permukaan Balok: " + lp);
            System.out.println("Volume Balok:" + vol);
            System.out.println();
        }

        input.close();
    }
}