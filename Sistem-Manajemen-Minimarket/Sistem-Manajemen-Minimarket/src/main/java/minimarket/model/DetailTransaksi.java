/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minimarket.model;

/**
 *
 * @author ThinkPad T14 G2
 */

public class DetailTransaksi {

    private final Produk produk;
    private int jumlah;

    public DetailTransaksi(Produk produk, int jumlah) {
        if (produk == null) {
            throw new IllegalArgumentException(
                    "Produk tidak boleh kosong.");
        }

        if (jumlah <= 0) {
            throw new IllegalArgumentException(
                    "Jumlah produk harus lebih dari nol.");
        }

        this.produk = produk;
        this.jumlah = jumlah;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void tambahJumlah(int tambahan) {
        if (tambahan <= 0) {
            throw new IllegalArgumentException(
                    "Jumlah tambahan harus lebih dari nol.");
        }

        jumlah += tambahan;
    }

    public double hitungSubtotal() {
        return produk.getHarga() * jumlah;
    }

    public void tampilkanDetail() {
        System.out.println(
                produk.getNamaProduk() + " | " + jumlah
                + " x Rp" + produk.getHarga()
                + " = Rp" + hitungSubtotal());
    }
}

