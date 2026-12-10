package soal4;

import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private List<Produk> daftarProduk;

    public Keranjang() {
        this.daftarProduk = new ArrayList<>();
    }

    public void tambah(Produk produk) {
        if (produk == null) {
            throw new IllegalArgumentException("Produk yang ditambahkan tidak boleh null.");
        }
        for (Produk item : daftarProduk) {
            if (item.getKode().equalsIgnoreCase(produk.getKode())) {
                throw new IllegalStateException(
                        "Produk dengan kode '" + produk.getKode() + "' sudah ada di dalam keranjang.");
            }
        }
        daftarProduk.add(produk);
    }

    public double hitungTotal() {
        double total = 0.0;
        for (Produk item : daftarProduk) {
            total += item.hitungHargaAkhir();
        }
        return total;
    }

    public void cetakStruk() {
        for (Produk item : daftarProduk) {
            System.out.printf("%s | %s | %s | Rp%.0f%n",
                    item.getKode(),
                    item.getNama(),
                    item.deskripsi(),
                    item.hitungHargaAkhir());
        }
        System.out.printf("TOTAL: Rp%.0f%n", hitungTotal());
    }

    public void hitungPerJenis() {
        int jumlahFisik = 0;
        int jumlahDigital = 0;
        int jumlahLangganan = 0;

        for (Produk item : daftarProduk) {
            if (item instanceof ProdukFisik) {
                ProdukFisik fisik = (ProdukFisik) item;
                if (fisik.getBeratKg() >= 0) {
                    jumlahFisik++;
                }
            } else if (item instanceof Langganan) {
                Langganan langganan = (Langganan) item;
                if (langganan.getDurasiBulan() > 0) {
                    jumlahLangganan++;
                }
            } else if (item instanceof ProdukDigital) {
                ProdukDigital digital = (ProdukDigital) item;
                if (digital.getUkuranMb() >= 0) {
                    jumlahDigital++;
                }
            }
        }

        System.out.println("Fisik: " + jumlahFisik
                + ", Digital: " + jumlahDigital
                + ", Langganan: " + jumlahLangganan);
    }
}
