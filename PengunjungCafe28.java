public class PengunjungCafe28 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor meja " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int totalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total (1 item): Rp" + totalBelanja(15000));
        System.out.println("Total (3 item): Rp" + totalBelanja(15000, 20000, 12000));
        System.out.println("Total (5 item): Rp" + totalBelanja(15000, 20000, 22000, 10000, 18000));
    }
}