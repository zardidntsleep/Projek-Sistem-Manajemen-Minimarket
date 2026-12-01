/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minimarket.utama;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import minimarket.manajemen.*;
import minimarket.model.*;
import minimarket.pembayaran.*;
import minimarket.repository.PenyimpananTransaksi;

/**
 *
 * @author ThinkPad T14 G2
 */

public class Main {

    private static final Scanner input = new Scanner(System.in);

    private static final ManajemenProduk manajemenProduk =
            new ManajemenProduk();

    private static final PenyimpananTransaksi penyimpanan =
            new PenyimpananTransaksi();

    private static final ArrayList<PelangganMember> daftarPelanggan =
            new ArrayList<>();

    private static Transaksi transaksiTerakhir;

    public static void main(String[] args) {

        Admin admin = new Admin(
                "A001", "Admin Utama", "admin", "123"
        );

        Kasir kasir = new Kasir(
                "K001", "Sinta", "kasir", "123"
        );

        isiDataAwal();

        boolean berjalan = true;

        while (berjalan) {

            System.out.println("\n==================================");
            System.out.println("   SISTEM MANAJEMEN MINIMARKET");
            System.out.println("==================================");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Kasir");
            System.out.println("0. Keluar");

            int pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {

                case 1:
                    if (login(admin)) {
                        System.out.println(
                                "\nSelamat datang, " + admin.getNama()
                        );
                        menuAdmin(admin);
                    } else {
                        System.out.println(
                                "Username atau password Admin salah."
                        );
                    }
                    break;

                case 2:
                    if (login(kasir)) {
                        System.out.println(
                                "\nSelamat datang, " + kasir.getNama()
                        );
                        menuKasir(kasir);
                    } else {
                        System.out.println(
                                "Username atau password Kasir salah."
                        );
                    }
                    break;

                case 0:
                    berjalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }

        System.out.println("\nTerima kasih telah menggunakan sistem.");
    }

    // DATA AWAL PROGRAM
    private static void isiDataAwal() {

        manajemenProduk.tambahProduk(
                new Produk(
                        "P001", "Indomie Goreng",
                        "Makanan", 3500, 100
                )
        );

        manajemenProduk.tambahProduk(
                new Produk(
                        "P002", "Aqua 600 ml",
                        "Minuman", 4000, 50
                )
        );

        daftarPelanggan.add(
                new PelangganMember(
                        "C001", "Ayuna", "08123456789", true
                )
        );
    }

    // LOGIN PENGGUNA
    private static boolean login(Pengguna pengguna) {

        System.out.println("\n========== LOGIN ==========");

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        return pengguna.login(username, password);
    }

    // MENU ADMIN
    private static void menuAdmin(Admin admin) {

        boolean aktif = true;

        while (aktif) {

            System.out.println("\n========== MENU ADMIN ==========");
            System.out.println("1. Kelola Produk");
            System.out.println("2. Lihat Laporan Bulanan");
            System.out.println("0. Logout");

            int pilihan = bacaInt("Pilih menu: ");

            try {

                switch (pilihan) {

                    case 1:
                        menuKelolaProduk();
                        break;

                    case 2:
                        tampilkanLaporan();
                        break;

                    case 0:
                        admin.logout();
                        aktif = false;
                        break;

                    default:
                        System.out.println(
                                "Pilihan tidak tersedia."
                        );
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        }
    }

    // MENU KASIR
    private static void menuKasir(Kasir kasir) {

        boolean aktif = true;

        while (aktif) {

            System.out.println("\n========== MENU KASIR ==========");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Kelola Pelanggan");
            System.out.println("3. Lakukan Transaksi");
            System.out.println("4. Cetak Nota");
            System.out.println("0. Logout");

            int pilihan = bacaInt("Pilih menu: ");

            try {

                switch (pilihan) {

                    case 1:
                        manajemenProduk.tampilkanSemuaProduk();
                        break;

                    case 2:
                        menuPelanggan();
                        break;

                    case 3:
                        lakukanTransaksi(kasir);
                        break;

                    case 4:
                        cetakNota();
                        break;

                    case 0:
                        kasir.logout();
                        aktif = false;
                        break;

                    default:
                        System.out.println(
                                "Pilihan tidak tersedia."
                        );
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        }
    }

    // KELOLA PRODUK - KHUSUS ADMIN
    private static void menuKelolaProduk() {

        boolean aktif = true;

        while (aktif) {

            System.out.println("\n========== KELOLA PRODUK ==========");
            System.out.println("1. Tampilkan Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Ubah Harga Produk");
            System.out.println("4. Tambah Stok Produk");
            System.out.println("5. Hapus Produk");
            System.out.println("0. Kembali");

            int pilihan = bacaInt("Pilih menu: ");

            try {

                switch (pilihan) {

                    case 1:
                        manajemenProduk.tampilkanSemuaProduk();
                        break;

                    case 2:
                        tambahProduk();
                        break;

                    case 3:
                        ubahHargaProduk();
                        break;

                    case 4:
                        tambahStokProduk();
                        break;

                    case 5:
                        hapusProduk();
                        break;

                    case 0:
                        aktif = false;
                        break;

                    default:
                        System.out.println(
                                "Pilihan tidak tersedia."
                        );
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        }
    }

    // TAMBAH PRODUK
    private static void tambahProduk() {

        System.out.println("\n--- TAMBAH PRODUK ---");

        System.out.print("Kode produk: ");
        String kode = input.nextLine();

        System.out.print("Nama produk: ");
        String nama = input.nextLine();

        System.out.print("Kategori: ");
        String kategori = input.nextLine();

        double harga = bacaDouble("Harga produk: ");
        int stok = bacaInt("Stok awal: ");

        Produk produk = new Produk(
                kode, nama, kategori, harga, stok
        );

        manajemenProduk.tambahProduk(produk);
    }

    // UBAH HARGA PRODUK
    private static void ubahHargaProduk() {

        manajemenProduk.tampilkanSemuaProduk();

        System.out.print("\nKode produk: ");
        String kode = input.nextLine();

        double hargaBaru = bacaDouble("Harga baru: ");

        manajemenProduk.ubahHarga(kode, hargaBaru);
    }

    // TAMBAH STOK PRODUK
    private static void tambahStokProduk() {

        manajemenProduk.tampilkanSemuaProduk();

        System.out.print("\nKode produk: ");
        String kode = input.nextLine();

        Produk produk = manajemenProduk.cariProduk(kode);

        if (produk == null) {
            throw new IllegalArgumentException(
                    "Produk tidak ditemukan."
            );
        }

        int jumlah = bacaInt("Jumlah stok tambahan: ");

        produk.tambahStok(jumlah);

        System.out.println("Stok berhasil ditambahkan.");
        System.out.println("Stok sekarang: " + produk.getStok());
    }

    // HAPUS PRODUK
    private static void hapusProduk() {

        manajemenProduk.tampilkanSemuaProduk();

        System.out.print("\nKode produk yang dihapus: ");
        String kode = input.nextLine();

        manajemenProduk.hapusProduk(kode);
    }

    // LAPORAN BULANAN - KHUSUS ADMIN
    private static void tampilkanLaporan() {

        int bulan = bacaInt("Masukkan bulan (1-12): ");
        int tahun = bacaInt("Masukkan tahun: ");

        LaporanPenjualan laporan =
                new LaporanPenjualan(penyimpanan);

        laporan.tampilkanLaporan(bulan, tahun);
    }

    // KELOLA PELANGGAN - KASIR
    private static void menuPelanggan() {

        boolean aktif = true;

        while (aktif) {

            System.out.println("\n========== KELOLA PELANGGAN ==========");
            System.out.println("1. Tampilkan Pelanggan");
            System.out.println("2. Tambah Pelanggan");
            System.out.println("0. Kembali");

            int pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {

                case 1:
                    tampilkanPelanggan();
                    break;

                case 2:
                    tambahPelanggan();
                    break;

                case 0:
                    aktif = false;
                    break;

                default:
                    System.out.println(
                            "Pilihan tidak tersedia."
                    );
            }
        }
    }

    // TAMPILKAN PELANGGAN
    private static void tampilkanPelanggan() {

        System.out.println("\nDAFTAR PELANGGAN");

        if (daftarPelanggan.isEmpty()) {
            System.out.println("Belum ada pelanggan.");
            return;
        }

        for (PelangganMember pelanggan : daftarPelanggan) {
            pelanggan.tampilkanData();
        }
    }

    // TAMBAH PELANGGAN
    private static void tambahPelanggan() {

        System.out.println("\n--- TAMBAH PELANGGAN ---");

        System.out.print("ID pelanggan: ");
        String id = input.nextLine();

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();

        System.out.print("Nomor telepon: ");
        String telepon = input.nextLine();

        for (PelangganMember pelanggan : daftarPelanggan) {

            if (pelanggan.getIdPelanggan().equalsIgnoreCase(id)
                    || pelanggan.getNoTelepon().equals(telepon)) {

                System.out.println(
                        "ID atau nomor telepon sudah digunakan."
                );
                return;
            }
        }

        System.out.print("Apakah pelanggan member? (y/n): ");

        boolean member =
                input.nextLine().equalsIgnoreCase("y");

        daftarPelanggan.add(
                new PelangganMember(id, nama, telepon, member)
        );

        System.out.println("Pelanggan berhasil ditambahkan.");
    }

    // MEMILIH PELANGGAN
    private static PelangganMember pilihPelanggan() {

        System.out.println("\nDAFTAR PELANGGAN");

        tampilkanPelanggan();

        System.out.print(
                "\nMasukkan nomor telepon pelanggan "
                + "(kosong jika pelanggan umum): "
        );

        String nomor = input.nextLine();

        if (nomor.isBlank()) {
            return null;
        }

        for (PelangganMember pelanggan : daftarPelanggan) {

            if (pelanggan.getNoTelepon().equals(nomor)) {
                return pelanggan;
            }
        }

        System.out.println(
                "Pelanggan tidak ditemukan. Transaksi sebagai pelanggan umum."
        );

        return null;
    }

    // MELAKUKAN TRANSAKSI
    private static void lakukanTransaksi(Kasir kasir) {

        System.out.println("\n========== TRANSAKSI BARU ==========");

        manajemenProduk.tampilkanSemuaProduk();

        PelangganMember pelanggan = pilihPelanggan();

        Transaksi transaksi = new Transaksi(
                "TRX-" + System.currentTimeMillis(),
                LocalDate.now().toString(),
                kasir,
                pelanggan
        );

        boolean tambahLagi = true;

        while (tambahLagi) {

            System.out.print("\nMasukkan kode produk: ");
            String kode = input.nextLine();

            Produk produk = manajemenProduk.cariProduk(kode);

            if (produk == null) {
                System.out.println("Produk tidak ditemukan.");
            } else {

                int jumlah = bacaInt("Jumlah pembelian: ");

                try {
                    transaksi.tambahDetail(
                            new DetailTransaksi(produk, jumlah)
                    );

                    System.out.println(
                            "Produk berhasil dimasukkan ke transaksi."
                    );

                } catch (IllegalArgumentException e) {
                    System.out.println("Gagal: " + e.getMessage());
                }
            }

            System.out.print("Tambah produk lain? (y/n): ");

            tambahLagi =
                    input.nextLine().equalsIgnoreCase("y");
        }

        if (transaksi.getDaftarDetail().isEmpty()) {
            System.out.println(
                    "Transaksi dibatalkan karena belum ada barang."
            );
            return;
        }

        System.out.println("\n========== RINGKASAN TRANSAKSI ==========");

        transaksi.hitungTotal();
        transaksi.tampilkanTransaksi();

        System.out.println("\nPILIH METODE PEMBAYARAN");
        System.out.println("1. Tunai");
        System.out.println("2. QRIS");

        int metode = bacaInt("Pilih metode pembayaran: ");

        boolean berhasil = false;

        if (metode == 1) {

            double uang = bacaDouble("Masukkan uang pembayaran: ");

            berhasil = transaksi.prosesPembayaran(
                    new Tunai(uang)
            );

        } else if (metode == 2) {

            System.out.print("Nomor referensi QRIS: ");
            String referensi = input.nextLine();

            berhasil = transaksi.prosesPembayaran(
                    new QRIS(referensi)
            );

        } else {
            System.out.println(
                    "Metode pembayaran tidak tersedia."
            );
            return;
        }

        if (berhasil) {

            penyimpanan.simpanTransaksi(transaksi);

            transaksiTerakhir = transaksi;

            System.out.println(
                    "\nTransaksi berhasil diselesaikan."
            );

            System.out.println(
                    "Nota dapat dicetak melalui menu Cetak Nota."
            );

        } else {

            System.out.println(
                    "\nTransaksi gagal. Stok tidak dikurangi."
            );
        }
    }

    // CETAK NOTA
    private static void cetakNota() {

        if (transaksiTerakhir == null) {

            System.out.println(
                    "Belum ada transaksi berhasil pada sesi ini."
            );

            return;
        }

        Nota nota = new Nota(transaksiTerakhir);
        nota.cetakNota();
    }

    // INPUT INTEGER
    private static int bacaInt(String pesan) {

        while (true) {

            try {
                System.out.print(pesan);

                return Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa angka bulat."
                );
            }
        }
    }

    // INPUT DOUBLE
    private static double bacaDouble(String pesan) {

        while (true) {

            try {
                System.out.print(pesan);

                return Double.parseDouble(input.nextLine());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa angka."
                );
            }
        }
    }
}
