import java.util.Scanner;

public class RekapLaundry28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String layanan[] = new String[jmlLayanan];
        int hargaPerKg[] = new int[jmlLayanan];
        int data[][] = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println("Data layanan ke-" + (i + 1));
            System.out.print("Nama layanan: ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg: ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }

        inputDataHarian(data, layanan, sc);
        Tabel(data, layanan, hargaPerKg);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        Pendapatan(data, layanan, hargaPerKg);

        sc.close();
    }

    static void inputDataHarian(int data[][], String[] layanan, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Masukkan berat (kg) pada layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.println("Hari ke-" + (j + 1) + ":");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void Tabel(int data[][], String[] layanan, int hargaPerKilo[]) {

        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-11s", "Hari ke-" + (j + 1));
        }
        System.out.println("\n---------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKilo[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-11d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("======================================================================");
    }

    static int totalPerLayanan(int data[][], int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int data[][], String[] layanan) {
        int idxTerbesar = 0;
        int beratTerbesar = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            if (totalBerat > beratTerbesar) {
                beratTerbesar = totalBerat;
                idxTerbesar = i;
            }
        }
        System.out.println("Layanan dengan berat tertinggi: " + layanan[idxTerbesar] + " (" + beratTerbesar + " kg)");
    }

    static int hariTersibuk(int data[][]) {
        int idxHariSibuk = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariSibuk = j;
            }
        }
        return idxHariSibuk;
    }

    static void Pendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        int totalsemua = 0;
        System.out.println("Total pendapatan selama " + data[0].length + " Hari");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * hargaPerKg[i];
            totalsemua += pendapatanLayanan;
            System.out.printf("%-15s : Rp%,d\n", layanan[i], pendapatanLayanan);
        }
        System.out.printf("Total Pendapatan: Rp%,d\n", totalsemua);
    }
}