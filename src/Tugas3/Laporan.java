package Tugas3;

import java.time.LocalDateTime;

/**
 * Kelas Laporan merepresentasikan satu laporan hama yang dikirim oleh pengguna.
 * Setiap laporan berisi teks laporan dan waktu kapan laporan dibuat.
 *
 * @author Pascal
 * @version 1.0
 */
public class Laporan {
    private String isi;
    private LocalDateTime waktu;

    /**
     * Membuat objek Laporan baru dengan isi tertentu.
     * Waktu laporan otomatis diset pada saat objek dibuat.
     *
     * @param isi teks laporan yang dimasukkan pengguna
     */
    public Laporan(String isi) {
        this.isi = isi;
        this.waktu = LocalDateTime.now();
    }

    /**
     * Mengambil isi laporan.
     *
     * @return isi laporan
     */
    public String getIsi() {
        return isi;
    }

    /**
     * Mengubah isi laporan.
     *
     * @param isi isi laporan baru
     */
    public void setIsi(String isi) {
        this.isi = isi;
    }

    /**
     * Mengambil waktu pembuatan laporan.
     *
     * @return waktu laporan dibuat
     */
    public LocalDateTime getWaktu() {
        return waktu;
    }
}

