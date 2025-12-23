/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author ASUS
 */
public class Main extends InputPenumpang{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Main m = new Main();

        System.out.print("Masukkan Nama Penumpang : ");
        String nama = m.input.nextLine();

        System.out.print("Masukkan No Tiket       : ");
        String noTiket = m.input.nextLine();

        System.out.print("Jenis Penumpang (1.Reguler | 2.VIP): ");
        int jenis = m.input.nextInt();

        Penumpang p;

        if (jenis == 1) {
            p = new PenumpangReguler(nama, noTiket);
        } else {
            p = new PenumpangVIP(nama, noTiket);
        }

        System.out.println("\n=== DATA PENUMPANG ===");
        p.tampilkanData(true);
    }
}
  
 
