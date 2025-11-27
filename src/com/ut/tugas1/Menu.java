package com.ut.tugas1;


/**
 *
 * @author  054128848
 * @author  Ge Valent Nikolas
 */
public class Menu {
    // Atribut/Variabel Instansi
    private String nama;
    private double harga;
    private String kategori; // "Makanan" atau "Minuman"

    // Constructor untuk inisialisasi Object Menu
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Method Getter
    public String getNama() {
        return this.nama;
    }

    public double getHarga() {
        return this.harga;
    }

    public String getKategori() {
        return this.kategori;
    }
}
