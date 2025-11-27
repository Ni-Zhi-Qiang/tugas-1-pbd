package com.ut.tugas1;

/**
 * @author 054128848
 * @author Ge Valent Nikolas
 */
import java.util.Scanner;

public class Main {
    // Array statis daftar menu
    private static Menu[] daftarMenu = {
        // Kategori Makanan (Index 0-3)
        new Menu("Nasi Goreng", 25000, "Makanan"),
        new Menu("Ayam Geprek", 22000, "Makanan"),
        new Menu("Nasi Padang", 30000, "Makanan"),
        new Menu("Sate Ayam", 28000, "Makanan"),
        // Kategori Minuman (Index 4-7)
        new Menu("Es Teh Manis", 5000, "Minuman"),
        new Menu("Es Jeruk", 8000, "Minuman"),
        new Menu("Kopi Susu", 15000, "Minuman"),
        new Menu("Jus Alpukat", 18000, "Minuman")
    };
    
    // Variabel Instansi untuk menyimpan hasil pesanan (maks 4)
    private String[] pesananNama = new String[4];
    private int[] pesananJumlah = new int[4];
    private int jumlahPesanan = 0; 

    /**
     * Method utama untuk menjalankan aplikasi.
     */
    public static void main(String[] args) {
        Main app = new Main();
        app.tampilkanMenu();
        
        Scanner input = new Scanner(System.in);
        app.terimaPesanan(input);
        
        // Memanggil Method untuk perhitungan dan pencetakan
        double totalAwal = app.hitungTotalAwal();
        app.cetakStruk(totalAwal);

        input.close();
    }
    
    /**
     * Menampilkan daftar menu makanan dan minuman tanpa menggunakan looping,
     * melainkan akses array eksplisit.
     */
    public void tampilkanMenu() {
        System.out.println("======================================");
        System.out.println("       DAFTAR MENU RESTORAN AJA       ");
        System.out.println("======================================");
        
        System.out.println("\n--- MAKANAN ---");
        // Makanan (Index 0 s/d 3)
        if (daftarMenu[0].getKategori().equals("Makanan")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[0].getNama(), daftarMenu[0].getHarga());
        }
        if (daftarMenu[1].getKategori().equals("Makanan")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[1].getNama(), daftarMenu[1].getHarga());
        }
        if (daftarMenu[2].getKategori().equals("Makanan")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[2].getNama(), daftarMenu[2].getHarga());
        }
        if (daftarMenu[3].getKategori().equals("Makanan")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[3].getNama(), daftarMenu[3].getHarga());
        }
        
        System.out.println("\n--- MINUMAN ---");
        // Minuman (Index 4 s/d 7)
        if (daftarMenu[4].getKategori().equals("Minuman")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[4].getNama(), daftarMenu[4].getHarga());
        }
        if (daftarMenu[5].getKategori().equals("Minuman")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[5].getNama(), daftarMenu[5].getHarga());
        }
        if (daftarMenu[6].getKategori().equals("Minuman")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[6].getNama(), daftarMenu[6].getHarga());
        }
        if (daftarMenu[7].getKategori().equals("Minuman")) {
            System.out.printf("%-15s Rp %,.0f%n", daftarMenu[7].getNama(), daftarMenu[7].getHarga());
        }
        System.out.println("======================================");
    }
    
    /**
     * Menerima input pesanan dari pelanggan (maksimal 4 item) TANPA LOOP.
     * Menggunakan 'return' untuk menghentikan input jika nama menu kosong.
     * @param input Scanner object untuk menerima input.
     */
    public void terimaPesanan(Scanner input) {
        System.out.println("\nSILAKAN MASUKKAN PESANAN ANDA (Maksimal 4 Jenis Menu).");
        System.out.println("Tekan ENTER pada 'Nama Menu' untuk menyelesaikan pesanan.");

        // --- Menu 1 ---
        System.out.print("\nMenu 1 (Nama Menu) = ");
        String namaMenu1 = input.nextLine();
        
        if (!namaMenu1.trim().isEmpty()) {
            int jumlah1 = 0;
            System.out.print("Jumlah Menu 1 = ");
            try {
                // Keamanan Input: Mencegah NumberFormatException
                String inputJumlahStr = input.nextLine();
                if (!inputJumlahStr.trim().isEmpty()) {
                     jumlah1 = Integer.parseInt(inputJumlahStr);
                }
            } catch (NumberFormatException e) {
                // Input jumlah tidak valid, jumlah tetap 0
            }
            
            if (jumlah1 > 0) {
                this.pesananNama[0] = namaMenu1;
                this.pesananJumlah[0] = jumlah1;
                this.jumlahPesanan++;
            } else {
                 System.out.println("Menu 1 diabaikan karena jumlah 0 atau tidak valid.");
            }
        } else {
             System.out.println("Pesanan selesai setelah Menu 1. Menghitung total...");
             return; // Menghentikan metode dan lanjut ke perhitungan
        }
        
        // --- Menu 2 ---
        System.out.print("\nMenu 2 (Nama Menu) = ");
        String namaMenu2 = input.nextLine();
        
        if (!namaMenu2.trim().isEmpty()) {
            int jumlah2 = 0;
            System.out.print("Jumlah Menu 2 = ");
            try {
                String inputJumlahStr = input.nextLine();
                if (!inputJumlahStr.trim().isEmpty()) {
                     jumlah2 = Integer.parseInt(inputJumlahStr);
                }
            } catch (NumberFormatException e) {
            }
            
            if (jumlah2 > 0) {
                this.pesananNama[1] = namaMenu2;
                this.pesananJumlah[1] = jumlah2;
                this.jumlahPesanan++;
            } else {
                 System.out.println("Menu 2 diabaikan karena jumlah 0 atau tidak valid.");
            }
        } else {
             System.out.println("Pesanan selesai setelah Menu 2. Menghitung total...");
             return; // Menghentikan metode dan lanjut ke perhitungan
        }
        
        // --- Menu 3 ---
        System.out.print("\nMenu 3 (Nama Menu) = ");
        String namaMenu3 = input.nextLine();
        
        if (!namaMenu3.trim().isEmpty()) {
            int jumlah3 = 0;
            System.out.print("Jumlah Menu 3 = ");
            try {
                String inputJumlahStr = input.nextLine();
                if (!inputJumlahStr.trim().isEmpty()) {
                     jumlah3 = Integer.parseInt(inputJumlahStr);
                }
            } catch (NumberFormatException e) {
            }
            
            if (jumlah3 > 0) {
                this.pesananNama[2] = namaMenu3;
                this.pesananJumlah[2] = jumlah3;
                this.jumlahPesanan++;
            } else {
                 System.out.println("Menu 3 diabaikan karena jumlah 0 atau tidak valid.");
            }
        } else {
             System.out.println("Pesanan selesai setelah Menu 3. Menghitung total...");
             return; // Menghentikan metode dan lanjut ke perhitungan
        }
        
        // --- Menu 4 ---
        System.out.print("\nMenu 4 (Nama Menu) = ");
        String namaMenu4 = input.nextLine();
        
        if (!namaMenu4.trim().isEmpty()) {
            int jumlah4 = 0;
            System.out.print("Jumlah Menu 4 = ");
            try {
                String inputJumlahStr = input.nextLine();
                if (!inputJumlahStr.trim().isEmpty()) {
                     jumlah4 = Integer.parseInt(inputJumlahStr);
                }
            } catch (NumberFormatException e) {
            }
            
            if (jumlah4 > 0) {
                this.pesananNama[3] = namaMenu4;
                this.pesananJumlah[3] = jumlah4;
                this.jumlahPesanan++;
            } else {
                 System.out.println("Menu 4 diabaikan karena jumlah 0 atau tidak valid.");
            }
        } else {
             System.out.println("Pesanan selesai setelah Menu 4. Menghitung total...");
             return; // Menghentikan metode dan lanjut ke perhitungan
        }
    }
    
    /**
     * Mencari harga menu berdasarkan nama menggunakan struktur if-else if.
     * @param nama Nama menu yang dicari.
     * @return Harga menu atau 0.0 jika tidak ditemukan.
     */
    private double cariHargaMenu(String nama) {
        // Cek 8 item statis tanpa looping
        if (daftarMenu[0].getNama().equalsIgnoreCase(nama)) return daftarMenu[0].getHarga();
        else if (daftarMenu[1].getNama().equalsIgnoreCase(nama)) return daftarMenu[1].getHarga();
        else if (daftarMenu[2].getNama().equalsIgnoreCase(nama)) return daftarMenu[2].getHarga();
        else if (daftarMenu[3].getNama().equalsIgnoreCase(nama)) return daftarMenu[3].getHarga();
        else if (daftarMenu[4].getNama().equalsIgnoreCase(nama)) return daftarMenu[4].getHarga();
        else if (daftarMenu[5].getNama().equalsIgnoreCase(nama)) return daftarMenu[5].getHarga();
        else if (daftarMenu[6].getNama().equalsIgnoreCase(nama)) return daftarMenu[6].getHarga();
        else if (daftarMenu[7].getNama().equalsIgnoreCase(nama)) return daftarMenu[7].getHarga();
        
        return 0.0; // Jika tidak ditemukan
    }
    
    /**
     * Menghitung total biaya pesanan sebelum pajak/biaya layanan TANPA LOOP.
     * @return Total biaya awal.
     */
    public double hitungTotalAwal() {
        double total = 0.0;
        
        // Proses 4 item pesanan (tanpa looping)
        if (this.pesananNama[0] != null) {
            total += this.cariHargaMenu(this.pesananNama[0]) * this.pesananJumlah[0];
        }
        if (this.pesananNama[1] != null) {
            total += this.cariHargaMenu(this.pesananNama[1]) * this.pesananJumlah[1];
        }
        if (this.pesananNama[2] != null) {
            total += this.cariHargaMenu(this.pesananNama[2]) * this.pesananJumlah[2];
        }
        if (this.pesananNama[3] != null) {
            total += this.cariHargaMenu(this.pesananNama[3]) * this.pesananJumlah[3];
        }
        
        return total;
    }
    
    /**
     * Mencetak struk pesanan, menghitung diskon/penawaran, pajak, dan total akhir.
     * Pencetakan item pesanan TANPA LOOP.
     * @param totalAwal Total biaya pesanan sebelum diskon/pajak.
     */
    public void cetakStruk(double totalAwal) {
        final double PAJAK_PERSEN = 0.10; // Variabel Keyword 'final'
        final double BIAYA_LAYANAN = 20000;
        double diskon = 0.0;
        boolean isBeliSatuGratisSatu = false;
        double totalSetelahDiskon = totalAwal;

        System.out.println("\n\n======================================");
        System.out.println("          STRUK PEMBAYARAN            ");
        System.out.println("======================================");
        System.out.printf("%-15s %5s %10s %10s%n", "Menu", "Qty", "Harga", "Subtotal");
        System.out.println("--------------------------------------");

        // Pencetakan Item Pesanan (Tanpa Looping) - Harga Selalu Normal
        if (this.pesananNama[0] != null) {
            double harga = cariHargaMenu(this.pesananNama[0]);
            double subtotal = harga * this.pesananJumlah[0];
            System.out.printf("%-15s %5d %,10.0f %,10.0f%n", this.pesananNama[0], this.pesananJumlah[0], harga, subtotal);
        }
        if (this.pesananNama[1] != null) {
            double harga = cariHargaMenu(this.pesananNama[1]);
            double subtotal = harga * this.pesananJumlah[1];
            System.out.printf("%-15s %5d %,10.0f %,10.0f%n", this.pesananNama[1], this.pesananJumlah[1], harga, subtotal);
        }
        if (this.pesananNama[2] != null) {
            double harga = cariHargaMenu(this.pesananNama[2]);
            double subtotal = harga * this.pesananJumlah[2];
            System.out.printf("%-15s %5d %,10.0f %,10.0f%n", this.pesananNama[2], this.pesananJumlah[2], harga, subtotal);
        }
        if (this.pesananNama[3] != null) {
            double harga = cariHargaMenu(this.pesananNama[3]);
            double subtotal = harga * this.pesananJumlah[3];
            System.out.printf("%-15s %5d %,10.0f %,10.0f%n", this.pesananNama[3], this.pesananJumlah[3], harga, subtotal);
        }

        System.out.println("--------------------------------------");
        System.out.printf("%-30s %,10.0f%n", "Total Biaya Pesanan Awal:", totalAwal);

        // --- IMPLEMENTASI STRUKTUR KEPUTUSAN UNTUK DISKON/PENAWARAN ---

        // Penawaran Beli Satu Gratis Satu (mengurangi totalSetelahDiskon)
        // Berlaku jika total > 50.000 DAN Es Teh Manis dipesan >= 2
        if (totalAwal > 50000.0) {
            
            // Cek B1G1 di setiap slot pesanan secara eksplisit (tanpa loop)
            if (this.pesananNama[0] != null && this.pesananNama[0].equalsIgnoreCase("Es Teh Manis") && this.pesananJumlah[0] >= 2) {
                totalSetelahDiskon -= cariHargaMenu("Es Teh Manis");
                isBeliSatuGratisSatu = true;
            } 
            else if (this.pesananNama[1] != null && this.pesananNama[1].equalsIgnoreCase("Es Teh Manis") && this.pesananJumlah[1] >= 2) {
                totalSetelahDiskon -= cariHargaMenu("Es Teh Manis");
                isBeliSatuGratisSatu = true;
            }
            else if (this.pesananNama[2] != null && this.pesananNama[2].equalsIgnoreCase("Es Teh Manis") && this.pesananJumlah[2] >= 2) {
                totalSetelahDiskon -= cariHargaMenu("Es Teh Manis");
                isBeliSatuGratisSatu = true;
            }
            else if (this.pesananNama[3] != null && this.pesananNama[3].equalsIgnoreCase("Es Teh Manis") && this.pesananJumlah[3] >= 2) {
                totalSetelahDiskon -= cariHargaMenu("Es Teh Manis");
                isBeliSatuGratisSatu = true;
            }
        }
        
        // Diskon 10% (Menggunakan If-Else)
        if (totalAwal > 100000.0) {
            diskon = totalAwal * 0.10;
            totalSetelahDiskon = totalAwal - diskon; 
            
            // Batalkan B1G1 jika diskon 10% lebih menguntungkan (tanpa loop)
            if (isBeliSatuGratisSatu && diskon > cariHargaMenu("Es Teh Manis")) {
                 isBeliSatuGratisSatu = false; 
                 totalSetelahDiskon = totalAwal - diskon; 
            }
        } 
        
        // Tampilkan diskon/penawaran
        if (diskon > 0.0) {
            System.out.printf("%-30s -%,10.0f%n", "Diskon 10%", diskon);
        } else if (isBeliSatuGratisSatu) { // Menggunakan If-Else If
             System.out.printf("%-30s -%,10.0f%n", "Penawaran B1G1 Minuman", cariHargaMenu("Es Teh Manis"));
        } else {
            System.out.printf("%-30s %,10.0f%n", "Diskon", 0.0);
        }
        
        // Perhitungan Akhir
        double biayaPajak = totalSetelahDiskon * PAJAK_PERSEN;
        double totalBayar = totalSetelahDiskon + biayaPajak + BIAYA_LAYANAN;

        System.out.printf("%-30s %,10.0f%n", "Total Setelah Diskon/Promo:", totalSetelahDiskon);
        System.out.printf("%-30s %,10.0f%n", "Biaya Pajak (" + (PAJAK_PERSEN * 100) + "%)", biayaPajak);
        System.out.printf("%-30s %,10.0f%n", "Biaya Pelayanan", BIAYA_LAYANAN);
        System.out.println("--------------------------------------");
        System.out.printf("%-30s %,10.0f%n", "TOTAL BAYAR", totalBayar);
        System.out.println("======================================");
    }
}
