package Tugas3;

import java.util.Scanner;

/**
 * Kelas utama yang menjadi titik awal eksekusi program.
 * Mengelola input pengguna, analisis laporan, serta penyimpanan riwayat laporan.
 *
 * @author Pascal
 * @version 1.0
 */
public class MainApp {
    private static final int MAX_HISTORY = 100;
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Fungsi utama program yang menjalankan sistem analisis hama.
     *
     * @param args argumen dari command line (tidak digunakan)
     */
    public static void main(String[] args) {
        PestAnalyzer analyzer = new PestAnalyzer();
        String ulangProgram = "y";
        int jumlahLaporan = 0;

        System.out.println("=== SISTEM PENANGANAN HAMA PERSAWAHAN ===");

        while (ulangProgram.equalsIgnoreCase("y")) {
            System.out.print("\nMasukkan laporan Anda: ");
            String inputLaporan = scanner.nextLine().toLowerCase();

            Laporan laporan = new Laporan(inputLaporan);

            String hasil = analyzer.analisisLaporan(laporan);
            System.out.println("\nHasil Analisis:");
            System.out.println(hasil);

            if (jumlahLaporan < MAX_HISTORY) {
                analyzer.tambahHistory(laporan);
                jumlahLaporan++;
            }

            System.out.print("\nApakah ingin memasukkan laporan lagi? (y/n): ");
            ulangProgram = scanner.nextLine();
        }

        System.out.println("Terima kasih telah menggunakan sistem ini!");
    }
}

