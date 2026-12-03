import java.util.InputMismatchException;
import java.util.Scanner;

public class KalkulatorPengisianEV {

    static final double BATAS_MAKS = 1_000_000;

    // Membaca angka desimal dengan validasi: angka, tidak negatif, tidak melebihi batas
    static double bacaDouble(Scanner sc, String pesan, boolean izinNol) {
        while (true) {
            System.out.print(pesan);
            String input = sc.nextLine().trim().replace(',', '.');
            try {
                double nilai = Double.parseDouble(input);
                if (nilai < 0) {
                    System.out.println("  [!] Nilai tidak boleh negatif.");
                } else if (nilai == 0 && !izinNol) {
                    System.out.println("  [!] Nilai tidak boleh nol.");
                } else if (nilai > BATAS_MAKS) {
                    System.out.println("  [!] Nilai melebihi batas maksimum (" + (long) BATAS_MAKS + ").");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input harus berupa angka.");
            }
        }
    }

    // Membaca persentase 0 - 100
    static double bacaPersen(Scanner sc, String pesan, boolean izinNol) {
        while (true) {
            double nilai = bacaDouble(sc, pesan, izinNol);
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
        System.out.println("   KALKULATOR PENGISIAN DAYA EV PREMIUM   ");
        System.out.println("==========================================");
        System.out.println("1. Hitung Kebutuhan Energi Pengisian");
        System.out.println("2. Hitung Waktu Pengisian");
        System.out.println("3. Hitung Biaya Pengisian Bulanan");
        System.out.println("4. Hitung Estimasi Jarak Tempuh");
        System.out.println("5. Informasi Program");
        System.out.println("6. Keluar");
        System.out.println("------------------------------------------");
    }

    // Menu 1: energi pengisian
    static void hitungEnergi(Scanner sc) {
        System.out.println("\n--- HITUNG KEBUTUHAN ENERGI PENGISIAN ---");
        double kapasitas = bacaDouble(sc, "Kapasitas baterai (kWh)      : ", false);
        double awal = bacaPersen(sc, "Level baterai awal (%)       : ", true);
        double akhir;
        while (true) {
            akhir = bacaPersen(sc, "Level baterai target (%)     : ", false);
            if (akhir > awal) break;
            System.out.println("  [!] Target harus lebih besar dari level awal.");
        }
        double efisiensi = bacaPersen(sc, "Efisiensi charger (%)        : ", false);

        double energiBaterai = kapasitas * (akhir - awal) / 100.0;
        double energiListrik = energiBaterai / (efisiensi / 100.0);

        System.out.println("\nHASIL:");
        System.out.printf("Energi masuk ke baterai : %.2f kWh%n", energiBaterai);
        System.out.printf("Energi dari listrik     : %.2f kWh%n", energiListrik);

        String kategori;
        if (energiListrik < 10) kategori = "Rendah";
        else if (energiListrik <= 40) kategori = "Sedang";
        else kategori = "Tinggi";
        System.out.println("Kategori pengisian      : " + kategori);
    }

    // Menu 2: waktu pengisian
    static void hitungWaktu(Scanner sc) {
        System.out.println("\n--- HITUNG WAKTU PENGISIAN ---");
        double energi = bacaDouble(sc, "Energi yang diisi (kWh)     : ", false);
        double dayaCharger = bacaDouble(sc, "Daya charger (kW)           : ", false);

        double jam = energi / dayaCharger;
        int jamBulat = (int) jam;
        int menit = (int) Math.round((jam - jamBulat) * 60);
        if (menit == 60) {
            jamBulat++;
            menit = 0;
        }

        System.out.println("\nHASIL:");
        System.out.printf("Lama pengisian : %.2f jam%n", jam);
        System.out.println("Atau           : " + jamBulat + " jam " + menit + " menit");

        String jenis;
        if (dayaCharger < 7) jenis = "Slow charging";
        else if (dayaCharger <= 22) jenis = "Medium charging (AC)";
        else jenis = "Fast charging (DC)";
        System.out.println("Jenis charger  : " + jenis);
    }

    // Menu 3: biaya bulanan
    static void hitungBiaya(Scanner sc) {
        System.out.println("\n--- HITUNG BIAYA PENGISIAN BULANAN ---");
        int jumlahIsi = bacaInt(sc, "Jumlah pengisian per bulan (1-31) : ", 1, 31);
        double energi = bacaDouble(sc, "Energi per pengisian (kWh)         : ", false);
        double tarif = bacaDouble(sc, "Tarif listrik (Rp/kWh)             : ", false);

        double totalEnergi = energi * jumlahIsi;
        double biaya = totalEnergi * tarif;

        System.out.println("\nHASIL:");
        System.out.println("Jumlah pengisian : " + jumlahIsi + " kali");
        System.out.printf("Total energi     : %.2f kWh%n", totalEnergi);
        System.out.printf("Tarif listrik    : Rp %,.0f / kWh%n", tarif);
        System.out.printf("Total biaya      : Rp %,.0f%n", biaya);
    }

    // Menu 4: jarak tempuh
    static void hitungJarak(Scanner sc) {
        System.out.println("\n--- HITUNG ESTIMASI JARAK TEMPUH ---");
        double energi = bacaDouble(sc, "Energi baterai tersedia (kWh)      : ", false);
        // konsumsi sebagai pembagi tidak boleh nol (izinNol = false)
        double konsumsi = bacaDouble(sc, "Konsumsi kendaraan (kWh/100 km)   : ", false);

        double jarak = energi / konsumsi * 100.0;

        System.out.println("\nHASIL:");
        System.out.printf("Estimasi jarak tempuh : %.1f km%n", jarak);
    }

    static void tampilInfo() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama program : Kalkulator Pengisian Daya EV Premium");
        System.out.println("Versi        : 1.0");
        System.out.println("Bahasa       : Java");
        System.out.println("Pembuat      : (isi nama kamu)");
        System.out.println("Tanggal rilis: 2 Desember 2026");
        System.out.println("\nFitur:");
        System.out.println("- Hitung kebutuhan energi pengisian");
        System.out.println("- Hitung waktu pengisian");
        System.out.println("- Hitung biaya pengisian bulanan");
        System.out.println("- Hitung estimasi jarak tempuh");
        System.out.println("- Validasi input angka, tidak negatif, batas maksimum");
        System.out.println("\nRumus:");
        System.out.println("E baterai = Kapasitas x (Akhir% - Awal%) / 100");
        System.out.println("E listrik = E baterai / Efisiensi");
        System.out.println("t         = E / P charger");
        System.out.println("Biaya     = E x Jumlah pengisian x Tarif");
        System.out.println("Jarak     = E / Konsumsi x 100");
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
                case 1: hitungEnergi(sc); break;
                case 2: hitungWaktu(sc); break;
                case 3: hitungBiaya(sc); break;
                case 4: hitungJarak(sc); break;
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
