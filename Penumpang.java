/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ASUS
 */
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    // ABSTRACT METHOD
    public abstract double hitungHargaTiket();

    // OVERLOADING METHOD
    public void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("No Tiket    : " + noTiket);
    }

    public void tampilkanData(boolean detail) {
        tampilkanData();
        if (detail) {
            System.out.println("Harga Tiket : Rp " + hitungHargaTiket());
        }
    }
}
    
