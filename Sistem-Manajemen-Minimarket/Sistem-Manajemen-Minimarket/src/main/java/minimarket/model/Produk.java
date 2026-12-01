
package minimarket.model;

public class Produk {

    private String kodeProduk;
    private String namaProduk;
    private String kategori;
    private double harga;

    public Produk(String kode, String nama, String kategori, double harga) {
        setKodeProduk(kode);
        setNamaProduk(nama);
        setKategori(kategori);
        setHarga(harga);
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public String getKategori() {
        return kategori;
    }

    public double getHarga() {
        return harga;
    }

    public void setKodeProduk(String kode) {
        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException(
                    "Kode produk tidak boleh kosong.");
        }
        this.kodeProduk = kode.trim();
    }

    public void setNamaProduk(String nama) {
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama produk tidak boleh kosong.");
        }
        this.namaProduk = nama.trim();
    }

    public void setKategori(String kategori) {
        if (kategori == null || kategori.isBlank()) {
            throw new IllegalArgumentException(
                    "Kategori tidak boleh kosong.");
        }
        this.kategori = kategori.trim();
    }

    public void setHarga(double harga) {
        if (!Double.isFinite(harga) || harga <= 0) {
            throw new IllegalArgumentException(
                    "Harga produk harus lebih dari nol.");
        }
        this.harga = harga;
    }

    public void tampilkanInfo() {
        System.out.println(
                kodeProduk + " | " + namaProduk + " | "
                + kategori + " | Rp" + harga);
    }
}
