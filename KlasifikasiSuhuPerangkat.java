import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Program Klasifikasi Kondisi Perangkat Elektronik Berdasarkan Suhu.
 * Fitur: input satu/banyak data, 4 kategori, rata-rata, jumlah per kategori,
 *        validasi input, riwayat, filter kategori, laporan statistik.
 */
public class KlasifikasiSuhuPerangkat {

    // ===================== KONSTANTA =====================
    static final double BATAS_NORMAL  = 20;   // di bawah ini  -> Dingin
    static final double BATAS_WASPADA = 60;   // mulai di sini -> Waspada
    static final double BATAS_KRITIS  = 80;   // mulai di sini -> Kritis
    static final double SUHU_MIN = -50, SUHU_MAX = 150;   // rentang input valid

    // ===================== ENUM KATEGORI =====================
    // Label dan saran disimpan bersama kategori agar tidak perlu if-else berulang.
    enum Kategori {
        DINGIN ("Dingin",  "Suhu terlalu rendah, periksa lingkungan sekitar perangkat."),
        NORMAL ("Normal",  "Perangkat bekerja dengan baik."),
        WASPADA("Waspada", "Suhu mulai tinggi, bersihkan ventilasi atau kurangi beban kerja."),
        KRITIS ("Kritis",  "Matikan perangkat segera untuk mencegah kerusakan!");

        final String label, saran;

        Kategori(String label, String saran) {
            this.label = label;
            this.saran = saran;
        }

        // Menentukan kategori dari suhu (inti klasifikasi)
        static Kategori dari(double suhu) {
            if (suhu < BATAS_NORMAL)  return DINGIN;
            if (suhu < BATAS_WASPADA) return NORMAL;
            if (suhu < BATAS_KRITIS)  return WASPADA;
            return KRITIS;
        }
    }

    // ===================== DATA PEMBACAAN =====================
    static class Pembacaan {
        final String perangkat;
        final double suhu;
        final Kategori kategori;

        Pembacaan(String perangkat, double suhu) {
            this.perangkat = perangkat;
            this.suhu = suhu;
            this.kategori = Kategori.dari(suhu);   // kategori dihitung sekali saat dibuat
        }
    }

    static final List<Pembacaan> riwayat = new ArrayList<>();
    static final Scanner input = new Scanner(System.in);

    // ===================== MAIN =====================
    public static void main(String[] args) {
        tampilMenu();                       // menu hanya ditampilkan sekali di awal
        int pilihan;
        do {
            pilihan = bacaPilihan();
            System.out.println();
            switch (pilihan) {
                case 1 -> tambahData();
                case 2 -> tambahBanyak();
                case 3 -> tampilRiwayat(null);
                case 4 -> tampilLaporan();
                case 5 -> filterKategori();
                case 6 -> hapusData();
                default -> System.out.println("Terima kasih, program selesai.");
            }
        } while (pilihan != 0);
    }

    // Membaca pilihan menu. Jika hanya menekan Enter, menu ditampilkan ulang.
    // Dengan cara ini hasil proses tidak tertimpa oleh menu.
    static int bacaPilihan() {
        while (true) {
            System.out.print("\nPilih menu (0-6, Enter = tampilkan menu): ");
            String s = input.nextLine().trim();
            if (s.isEmpty()) {
                tampilMenu();
                continue;
            }
            try {
                int n = Integer.parseInt(s);
                if (n >= 0 && n <= 6) return n;
            } catch (NumberFormatException e) {
                // jatuh ke pesan error di bawah
            }
            System.out.println("  Input tidak valid, masukkan angka 0-6.");
        }
    }

    static void tampilMenu() {
        System.out.println("\n========= KLASIFIKASI SUHU PERANGKAT ELEKTRONIK =========");
        System.out.println(" 1. Input satu data suhu");
        System.out.println(" 2. Input beberapa data suhu");
        System.out.println(" 3. Tampilkan semua riwayat");
        System.out.println(" 4. Laporan statistik (rata-rata & jumlah per kategori)");
        System.out.println(" 5. Filter riwayat berdasarkan kategori");
        System.out.println(" 6. Hapus semua data");
        System.out.println(" 0. Keluar");
        System.out.println("=========================================================");
    }

    // ===================== INPUT DATA =====================
    static void tambahData() {
        System.out.print("Nama perangkat : ");
        String nama = input.nextLine().trim();
        if (nama.isEmpty()) nama = "Perangkat-" + (riwayat.size() + 1);

        double suhu = bacaSuhu("Suhu (C)       : ");
        Pembacaan p = new Pembacaan(nama, suhu);
        riwayat.add(p);

        System.out.printf("  -> %s: %.1f C = %s | %s%n",
                p.perangkat, p.suhu, p.kategori.label.toUpperCase(), p.kategori.saran);
    }

    static void tambahBanyak() {
        int n = bacaInt("Jumlah data yang akan diinput (1-50): ", 1, 50);
        for (int i = 1; i <= n; i++) {
            System.out.printf("%n--- Data ke-%d dari %d ---%n", i, n);
            tambahData();
        }
        System.out.println("\n" + n + " data berhasil diproses.");
    }

    // Membaca bilangan bulat dengan validasi rentang
    static int bacaInt(String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan);
            try {
                int n = Integer.parseInt(input.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // jatuh ke pesan error di bawah
            }
            System.out.printf("  Input tidak valid, masukkan angka %d-%d.%n", min, max);
        }
    }

    // Membaca suhu (boleh memakai koma desimal) dengan validasi rentang
    static double bacaSuhu(String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                double s = Double.parseDouble(input.nextLine().trim().replace(',', '.'));
                if (s >= SUHU_MIN && s <= SUHU_MAX) return s;
            } catch (NumberFormatException e) {
                // jatuh ke pesan error di bawah
            }
            System.out.printf("  Suhu tidak valid, masukkan angka %.0f sampai %.0f.%n",
                    SUHU_MIN, SUHU_MAX);
        }
    }

    // ===================== TAMPILAN RIWAYAT =====================
    // filter == null -> tampilkan semua; selain itu hanya kategori tertentu
    static void tampilRiwayat(Kategori filter) {
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada data.");
            return;
        }
        System.out.printf("%-4s %-20s %10s  %-8s%n", "No", "Perangkat", "Suhu (C)", "Kategori");
        System.out.println("-".repeat(46));

        int tampil = 0;
        for (int i = 0; i < riwayat.size(); i++) {
            Pembacaan p = riwayat.get(i);
            if (filter != null && p.kategori != filter) continue;
            System.out.printf("%-4d %-20s %10.1f  %-8s%n",
                    i + 1, p.perangkat, p.suhu, p.kategori.label);
            tampil++;
        }
        System.out.println("-".repeat(46));
        System.out.println("Jumlah data ditampilkan: " + tampil);
    }

    static void filterKategori() {
        Kategori[] semua = Kategori.values();
        for (Kategori k : semua) {
            System.out.printf(" %d. %s%n", k.ordinal() + 1, k.label);
        }
        int pilih = bacaInt("Pilih kategori (1-" + semua.length + "): ", 1, semua.length);
        System.out.println();
        tampilRiwayat(semua[pilih - 1]);
    }

    // ===================== LAPORAN STATISTIK =====================
    static void tampilLaporan() {
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada data untuk dilaporkan.");
            return;
        }

        // Satu kali perulangan menghitung semua statistik sekaligus
        double total = 0;
        Pembacaan tertinggi = riwayat.get(0), terendah = riwayat.get(0);
        int[] jumlah = new int[Kategori.values().length];

        for (Pembacaan p : riwayat) {
            total += p.suhu;
            if (p.suhu > tertinggi.suhu) tertinggi = p;
            if (p.suhu < terendah.suhu)  terendah  = p;
            jumlah[p.kategori.ordinal()]++;
        }
        int n = riwayat.size();
        double rata = total / n;

        System.out.println("============== LAPORAN STATISTIK ==============");
        System.out.printf("Jumlah data      : %d%n", n);
        System.out.printf("Suhu rata-rata   : %.2f C%n", rata);
        System.out.printf("Suhu tertinggi   : %.1f C (%s)%n", tertinggi.suhu, tertinggi.perangkat);
        System.out.printf("Suhu terendah    : %.1f C (%s)%n", terendah.suhu, terendah.perangkat);

        System.out.println("\nJumlah data per kategori:");
        int dominan = 0;
        for (Kategori k : Kategori.values()) {
            int jml = jumlah[k.ordinal()];
            double persen = 100.0 * jml / n;
            System.out.printf("  %-8s: %2d data (%5.1f%%) %s%n",
                    k.label, jml, persen, "#".repeat((int) (persen / 5)));
            if (jml > jumlah[dominan]) dominan = k.ordinal();
        }

        Kategori status = Kategori.dari(rata);
        System.out.println("\nKategori dominan : " + Kategori.values()[dominan].label);
        System.out.println("Status keseluruhan (berdasarkan rata-rata): " + status.label);
        System.out.println("Saran            : " + status.saran);

        if (jumlah[Kategori.KRITIS.ordinal()] > 0) {
            System.out.printf("%n!! PERINGATAN: terdapat %d data berstatus KRITIS !!%n",
                    jumlah[Kategori.KRITIS.ordinal()]);
        }
        System.out.println("===============================================");
    }

    // ===================== HAPUS DATA =====================
    static void hapusData() {
        int jumlah = riwayat.size();
        riwayat.clear();
        System.out.println(jumlah + " data berhasil dihapus.");
    }
}