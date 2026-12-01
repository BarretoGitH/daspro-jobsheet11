import java.util.Scanner;
public class KubusLimas28 {
    public static int luasPersegi(int s) {
        return s * s;
    }

    public static int volumeKubus(int s) {
        return s * s * s;
    }

    public static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    public static double volumeLimasPersegi(int s, int t) {
        int luasAlas = luasPersegi(s);
        return (luasAlas * t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("Menu kubus & limas persegi");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s1 = sc.nextInt();
                    System.out.println("Luas Persegi: " + luasPersegi(s1));
                    break;

                case 2:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s2 = sc.nextInt();
                    System.out.println("Volume Kubus: " + volumeKubus(s2));
                    break;

                case 3:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s3 = sc.nextInt();
                    System.out.println("Luas Permukaan Kubus: " + luasPermukaanKubus(s3));
                    break;

                case 4:
                    System.out.print("Masukkan panjang sisi alas (s): ");
                    int s4 = sc.nextInt();
                    System.out.print("Masukkan tinggi limas (t): ");
                    int t4 = sc.nextInt();
                    System.out.println("Volume Limas Persegi: " + volumeLimasPersegi(s4, t4));
                    break;

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}