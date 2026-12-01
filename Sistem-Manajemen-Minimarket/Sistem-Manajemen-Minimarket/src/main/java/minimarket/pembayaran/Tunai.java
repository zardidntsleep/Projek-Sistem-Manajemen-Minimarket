/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minimarket.pembayaran;

/**
 *
 * @author ThinkPad T14 G2
 */
import minimarket.exception.PembayaranException;
import minimarket.exception.UangTidakCukupException;

public class Tunai implements Pembayaran {

    private double uangDibayar;
    private double kembalian;

    public Tunai(double uangDibayar) {

        if (!Double.isFinite(uangDibayar)
                || uangDibayar < 0) {
            throw new IllegalArgumentException(
                    "Uang pembayaran tidak valid.");
        }

        this.uangDibayar = uangDibayar;
        this.kembalian = 0;
    }

    @Override
    public boolean bayar(double total)
            throws PembayaranException {

        if (uangDibayar < total) {
            throw new UangTidakCukupException(
                    "Uang pembayaran kurang.");
        }

        kembalian = uangDibayar - total;

        System.out.println("Pembayaran tunai berhasil.");
        System.out.println("Kembalian: Rp" + kembalian);

        return true;
    }

    @Override
    public String getMetodePembayaran() {
        return "Tunai";
    }

    public double getKembalian() {
        return kembalian;
    }
}
