import java.util.Scanner;
public class RekapLaundry28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String layanan[] = { "Cuci kering", "Cuci setrika", "Setrika saja", "Express" };
        int hargaPerKg[] = { 6000, 8000, 5000, 12000 };
        String hari[] = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };
        int data[][] = new int[4][6];

        inputDataHarian(data, layanan, hari, sc);
        Tabel(data, layanan, hari, hargaPerKg);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk adalah: " + hari[idxSibuk]);

        Pendapatan(data, layanan, hargaPerKg);

        sc.close();
    }

    static void inputDataHarian(int data[][], String[] layanan, String[] hari, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Masukkan berat (kg) pada layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.println(hari[j] + ":");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void Tabel(int data[][], String[] layanan, String[] hari, int hargaPerKilo[]) {
        System.out.println(" Rekap Berat Cucian (KG) ");
        System.out.printf("%-15s, %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-8s", hari[j]);
        }
        System.out.println("\n---------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKilo[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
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
        System.out.println("Total pendapatan selama 6 Hari");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * hargaPerKg[i];
            totalsemua += pendapatanLayanan;
            System.out.printf("%-15s : Rp%,d\n", layanan[i], pendapatanLayanan);
        }
        System.out.printf("Total Pendapatan: Rp%,d", totalsemua);
    }

}