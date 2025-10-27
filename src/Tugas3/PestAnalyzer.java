package Tugas3;



import java.util.HashMap;
import java.util.Map;

/**
 * Kelas PestAnalyzer digunakan untuk menganalisis laporan pengguna
 * dan memberikan solusi sesuai jenis hama yang ditemukan.
 * Juga menyimpan riwayat laporan yang pernah dianalisis.
 *
 * @author Pascal
 * @version 1.0
 */
public class PestAnalyzer {

    private Map<String, String> solusiHama = new HashMap<>();
    private Laporan[] history = new Laporan[100];
    private int index = 0;

    /**
     * Konstruktor yang menginisialisasi daftar solusi hama.
     */
    public PestAnalyzer() {
        inisialisasiSolusi();
    }

    /**
     * Mengisi daftar solusi untuk setiap jenis hama.
     */
    private void inisialisasiSolusi() {
        solusiHama.put("wereng", "Gunakan pestisida imidakloprid, lakukan rotasi tanaman, dan jaga jarak tanam.");
        solusiHama.put("tikus", "Gunakan jebakan tikus, tanam serempak, dan perbaiki tanggul sawah.");
        solusiHama.put("ulat", "Gunakan insektisida klorpirifos, bersihkan gulma di sekitar sawah.");
        solusiHama.put("keong", "Keringkan sawah beberapa hari, pasang papan kayu jebakan, ambil manual keong.");
        solusiHama.put("hawar", "Gunakan varietas tahan penyakit, hindari pemupukan nitrogen berlebih.");
    }

    /**
     * Melakukan analisis terhadap isi laporan dan mencari kata kunci hama.
     * Jika ditemukan, akan mengembalikan solusi yang sesuai.
     *
     * @param laporan objek Laporan yang berisi teks laporan pengguna
     * @return string hasil analisis berisi jenis hama dan solusinya
     */
    public String analisisLaporan(Laporan laporan) {
        for (String hama : solusiHama.keySet()) {
            if (laporan.getIsi().contains(hama)) {
                return "- Ditemukan kata kunci: '" + hama + "'\n- Solusi: " + solusiHama.get(hama);
            }
        }
        return "Hama tidak dikenali. Silakan hubungi petugas penyuluh pertanian.";
    }

    /**
     * Menambahkan laporan ke dalam riwayat analisis.
     *
     * @param laporan laporan yang akan disimpan ke history
     */
    public void tambahHistory(Laporan laporan) {
        if (index < history.length) {
            history[index] = laporan;
            index++;
        }
    }

    /**
     * Mengambil seluruh riwayat laporan.
     *
     * @return array berisi objek Laporan yang pernah dianalisis
     */
    public Laporan[] getHistory() {
        return history;
    }

    /**
     * Mengambil daftar solusi hama.
     *
     * @return map berisi pasangan (nama hama, solusi)
     */
    public Map<String, String> getSolusiHama() {
        return solusiHama;
    }
}

