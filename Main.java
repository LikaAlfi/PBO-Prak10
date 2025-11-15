/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPraktikum10;

/**
 *
 * @author SYSTEM SSSD SATA
 */
public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== Daftar Produk ===");
        // PRODUK ELEKTRONIK
        Pembayaran setrika = new Elektronik();
        double hargaSetrika = 150000;
        System.out.println("Pajak Setrika: Rp " + setrika.hitungPajak(hargaSetrika));

        Pembayaran kipas = new Elektronik();
        double hargaKipas = 250000;
        System.out.println("Pajak Kipas: Rp " + kipas.hitungPajak(hargaKipas));

        // PRODUK MAKANAN
        Pembayaran coklat = new Makanan();
        double hargaCoklat = 20000;
        System.out.println("Pajak Coklat: Rp " + coklat.hitungPajak(hargaCoklat));

        Pembayaran taro = new Makanan();
        double hargaTaro = 10000;
        System.out.println("Pajak Taro: Rp " + taro.hitungPajak(hargaTaro));
    }
}
