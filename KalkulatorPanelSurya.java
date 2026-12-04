import java.util.Scanner;

public class KalkulatorPanelSurya {

    static final double BATAS_MAKS = 10_000_000_000.0;

    // Membaca angka desimal dengan validasi: angka, tidak negatif, tidak nol (opsional), tidak melebihi batas
    static double bacaDouble(Scanner sc, String pesan, boolean izinNol) {
        while (true) {
            System.out.print(pesan);
            String input = sc.nextLine().trim().replace(',', '.');
            try {
                double nilai = Double.parseDouble(input);
                if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                    System.out.println("  [!] Input tidak valid.");
                } else if (nilai < 0) {
                    System.out.println("  [!] Nilai tidak boleh negatif.");
                } else if (nilai == 0 && !izinNol) {
                    System.out.println("  [!] Nilai tidak boleh nol.");
                } else if (nilai > BATAS_MAKS) {
                    System.out.println("  [!] Nilai melebihi batas maksimum.");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input harus berupa angka.");
            }
        }
    }

    // Membaca persentase (0 - 100)
    static double bacaPersen(Scanner sc, String pesan) {
        while (true) {
            double nilai = bacaDouble(sc, pesan, false);
            if (nilai > 100) {
                System.out.println("  [!] Persentase tidak boleh lebih dari 100.");
            } else {
                return nilai;
            }
        }
    }

    // Membaca bilangan bulat dalam rentang tertentu
    static int bacaInt(Scanner sc, String pesan, int min, int maks) {
        while (true) {
            System.out.print(pesan);
            String input = sc.nextLine().trim();
            try {
                int nilai = Integer.parseInt(input);
                if (nilai < min || nilai > maks) {
                    System.out.println("  [!] Nilai harus antara " + min + " sampai " + maks + ".");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input harus berupa bilangan bulat.");
            }
        }
    }

    static void tampilMenu() {
        System.out.println("==========================================");
        System.out.println("  KALKULATOR PERENCANAAN PANEL SURYA RUMAH ");
        System.out.println("==========================================");
        System.out.println("1. Hitung Kebutuhan Energi Harian");
        System.out.println("2. Hitung Jumlah Panel Surya");
        System.out.println("3. Hitung Kapasitas Baterai");
        System.out.println("4. Hitung Penghematan dan Balik Modal");
        System.out.println("5. Informasi Program");
        System.out.println("6. Keluar");
        System.out.println("------------------------------------------");
    }

    // Menu 1: kebutuhan energi harian
    static void hitungEnergiHarian(Scanner sc) {
        System.out.println("\n--- HITUNG KEBUTUHAN ENERGI HARIAN ---");
        double daya = bacaDouble(sc, "Total daya beban (Watt)        : ", false);
        double jam = bacaDouble(sc, "Lama pemakaian per hari (jam) : ", false);
        while (jam > 24) {
            System.out.println("  [!] Lama pemakaian tidak boleh lebih dari 24 jam.");
            jam = bacaDouble(sc, "Lama pemakaian per hari (jam) : ", false);
        }

        double energi = daya * jam / 1000.0;
        double bulanan = energi * 30;

        System.out.println("\nHASIL:");
        System.out.printf("Energi harian  : %.2f kWh%n", energi);
        System.out.printf("Energi bulanan : %.2f kWh%n", bulanan);

        String kategori;
        if (energi < 3) kategori = "Kecil";
        else if (energi <= 8) kategori = "Sedang";
        else kategori = "Besar";
        System.out.println("Kategori beban : " + kategori);
    }

    // Menu 2: jumlah panel surya
    static void hitungPanel(Scanner sc) {
        System.out.println("\n--- HITUNG JUMLAH PANEL SURYA ---");
        double energi = bacaDouble(sc, "Kebutuhan energi (kWh/hari)         : ", false);
        double dayaPanel = bacaDouble(sc, "Daya satu panel (Wp)                : ", false);
        double jamPuncak = bacaDouble(sc, "Jam sinar matahari puncak (jam/hari): ", false);
        while (jamPuncak > 12) {
            System.out.println("  [!] Jam sinar matahari puncak maksimal 12 jam.");
            jamPuncak = bacaDouble(sc, "Jam sinar matahari puncak (jam/hari): ", false);
        }
        double efisiensi = bacaPersen(sc, "Efisiensi sistem (%)                : ");

        // Energi yang dihasilkan 1 panel per hari (kWh)
        double produksiPanel = (dayaPanel / 1000.0) * jamPuncak * (efisiensi / 100.0);
        double panelDesimal = energi / produksiPanel;
        int jumlahPanel = (int) Math.ceil(panelDesimal);
        double totalKwp = jumlahPanel * dayaPanel / 1000.0;

        System.out.println("\nHASIL:");
        System.out.printf("Produksi 1 panel   : %.2f kWh/hari%n", produksiPanel);
        System.out.printf("Panel dibutuhkan   : %.2f -> dibulatkan %d panel%n", panelDesimal, jumlahPanel);
        System.out.printf("Total kapasitas    : %.2f kWp%n", totalKwp);

        String skala;
        if (totalKwp < 3) skala = "Skala kecil";
        else if (totalKwp <= 6) skala = "Skala menengah";
        else skala = "Skala besar";
        System.out.println("Skala sistem       : " + skala);
    }

    // Menu 3: kapasitas baterai
    static void hitungBaterai(Scanner sc) {
        System.out.println("\n--- HITUNG KAPASITAS BATERAI ---");
        double energi = bacaDouble(sc, "Energi yang disimpan (kWh/hari) : ", false);
        int hari = bacaInt(sc, "Hari otonomi (1-7 hari)          : ", 1, 7);
        double dod = bacaPersen(sc, "Kedalaman pengosongan / DoD (%) : ");
        double tegangan = bacaDouble(sc, "Tegangan baterai (Volt)         : ", false);

        double kapasitasKwh = energi * hari / (dod / 100.0);
        double kapasitasAh = kapasitasKwh * 1000.0 / tegangan;

        System.out.println("\nHASIL:");
        System.out.printf("Kapasitas baterai : %.2f kWh%n", kapasitasKwh);
        System.out.printf("Kapasitas baterai : %.1f Ah pada %.0f V%n", kapasitasAh, tegangan);
    }

    // Menu 4: penghematan dan balik modal
    static void hitungBalikModal(Scanner sc) {
        System.out.println("\n--- HITUNG PENGHEMATAN DAN BALIK MODAL ---");
        double produksi = bacaDouble(sc, "Produksi energi (kWh/hari)  : ", false);
        double tarif = bacaDouble(sc, "Tarif listrik (Rp/kWh)       : ", false);
        double investasi = bacaDouble(sc, "Biaya investasi (Rp)         : ", false);

        double hemat = produksi * tarif;
        double hematBulan = hemat * 30;
        double hematTahun = hemat * 365;
        double balikModal = investasi / hematTahun; // hematTahun > 0 karena semua input tidak nol

        System.out.println("\nHASIL:");
        System.out.printf("Penghematan per hari  : Rp %,.0f%n", hemat);
        System.out.printf("Penghematan per bulan : Rp %,.0f%n", hematBulan);
        System.out.printf("Penghematan per tahun : Rp %,.0f%n", hematTahun);
        System.out.printf("Balik modal           : %.1f tahun%n", balikModal);

        String penilaian;
        if (balikModal <= 6) penilaian = "Sangat layak";
        else if (balikModal <= 10) penilaian = "Layak";
        else penilaian = "Kurang layak";
        System.out.println("Penilaian investasi   : " + penilaian);
    }

    static void tampilInfo() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama program : Kalkulator Perencanaan Panel Surya Rumah");
        System.out.println("Versi        : 1.0");
        System.out.println("Bahasa       : Java");
        System.out.println("Pembuat      : (isi nama kamu)");
        System.out.println("Tanggal rilis: 2 Desember 2026");
        System.out.println("\nFitur:");
        System.out.println("- Hitung kebutuhan energi harian");
        System.out.println("- Hitung jumlah panel surya");
        System.out.println("- Hitung kapasitas baterai");
        System.out.println("- Hitung penghematan dan balik modal");
        System.out.println("- Validasi input angka, tidak negatif, batas maksimum");
        System.out.println("\nRumus:");
        System.out.println("E harian   = Daya x Jam / 1000");
        System.out.println("Produksi   = Wp/1000 x Jam puncak x Efisiensi");
        System.out.println("Jml panel  = E harian / Produksi (dibulatkan ke atas)");
        System.out.println("Baterai    = E x Hari otonomi / DoD");
        System.out.println("Balik modal= Investasi / (E x 365 x Tarif)");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan = 0;

        do {
            tampilMenu();
            System.out.print("Masukkan pilihan (1-6): ");
            String input = sc.nextLine().trim();
            try {
                pilihan = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka bulat. Coba lagi.\n");
                pilihan = 0;
                continue;
            }

            switch (pilihan) {
                case 1: hitungEnergiHarian(sc); break;
                case 2: hitungPanel(sc); break;
                case 3: hitungBaterai(sc); break;
                case 4: hitungBalikModal(sc); break;
                case 5: tampilInfo(); break;
                case 6:
                    System.out.println("\nTerima kasih telah menggunakan program ini!");
                    break;
                default:
                    System.out.println("[!] Pilihan tidak tersedia.");
            }

            if (pilihan != 6) {
                System.out.print("\nTekan ENTER untuk kembali ke menu...");
                sc.nextLine();
                System.out.println();
            }
        } while (pilihan != 6);

        sc.close();
    }
}
