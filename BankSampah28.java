import java.util.Scanner;
public class BankSampah28 {

    public static double[] inputSetoran(int n, Scanner sc) {
        double[] dataSetoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            dataSetoran[i] = sc.nextDouble();
        }
        return dataSetoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("Setoran nasabah");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-: " + (i + 1) + " setoran= " + setoran[i] + " kg");
        }
    }

    public static double totalSetoran(double setoran[]) {
        double total = 0.0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    public static double hitungSaldo(double beratKg, double tarifPerKg) {
        return beratKg * tarifPerKg;
    }

    public static int nasabahTerbanyak(double setoran[]) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
         return idxTerbesar;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargaPerKg = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            sc.close();
            return;
        }

        double[] setoran = inputSetoran(n, sc);
        tampilSetoran(setoran);

        System.out.println(" Saldo tiap nasabah (tarif Rp3.000/kg) ");
        for (int i = 0; i < setoran.length; i++) {
            double saldoNasabah = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + " (" + setoran[i] + " kg): Rp " + saldoNasabah);
        }

        double totalBerat = totalSetoran(setoran);
        double totalSaldo = hitungSaldo(totalBerat, hargaPerKg);
        int idxTerbesar = nasabahTerbanyak(setoran);

        System.out.println("Total berat seluruh setoran : " + totalBerat + " kg");
        System.out.println("Total seluruh saldo         : Rp " + totalSaldo);
        System.out.println("Setoran terbesar            : Nasabah ke-" + (idxTerbesar + 1) + " (indeks " + idxTerbesar + ") dengan berat " + setoran[idxTerbesar] + " kg");

        sc.close();

    }
}