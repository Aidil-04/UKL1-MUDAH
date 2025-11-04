import java.util.Scanner;

public class EkspedisiBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data dari pengguna
        System.out.print("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan panjang paket (cm): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar paket (cm): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan tinggi paket (cm): ");
        double tinggi = input.nextDouble();

        // Hitung volume paket
        double volume = panjang * lebar * tinggi;

        // Tentukan biaya per kg berdasarkan jarak
        double biayaPerKg;
        if (jarak <= 10) {
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }

        // Hitung biaya utama
        double biayaUtama = berat * biayaPerKg;

        // Hitung biaya tambahan jika volume > 100 cm³
        double biayaTambahan = 0;
        if (volume > 100) {
            biayaTambahan = 50000;
        }

        // Hitung total biaya
        double totalBiaya = biayaUtama + biayaTambahan;

        // Tampilkan hasil
        System.out.println("\n=== Rincian Biaya Pengiriman ===");
        System.out.println("Berat paket      : " + berat + " kg");
        System.out.println("Jarak tempuh     : " + jarak + " km");
        System.out.println("Volume paket     : " + volume + " cm³");
        System.out.println("Biaya per kg     : Rp " + biayaPerKg);
        System.out.println("Biaya tambahan   : Rp " + biayaTambahan);
        System.out.println("------------------------------------");
        System.out.println("Total biaya kirim: Rp " + totalBiaya);
        input.close();
    }
}


