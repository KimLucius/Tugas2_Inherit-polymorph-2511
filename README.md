# Tugas 2 Praktikum Pemrograman Berorientasi Objek

* **Nama Lengkap:** Lukmanul Hakim Karva
* **NPM:** 250810701100011
* **Kelas Praktikum:** A
* **Tautan Repository:** `https://github.com/KimLucius/Tugas2_Inherit-polymorph-2511`

---

## Deskripsi Singkat
Repository ini berisi penyelesaian **Tugas 2 Praktikum Pemrograman Berorientasi Objek** yang berfokus pada penerapan konsep **Inheritance** (pewarisan, hak akses `protected`, `super`, dan *constructor chaining*), **Composition** (relasi *has-a* dan *defensive copy*), serta **Polimorfisme** (*method overriding*, *upcasting*, dan *downcasting* yang aman). Seluruh solusi diimplementasikan menggunakan bahasa pemrograman Java dalam empat package terpisah (`soal1` hingga `soal4`) sesuai standar dokumentasi Javadoc dan konvensi kode bersih.

---

## Fitur Utama
* **Soal 1 — Katalog Perangkat Elektronik (`soal1`):** Menghitung pajak perangkat elektronik (10%), potongan harga promo khusus laptop, serta otomatis menambahkan masa garansi ekstra 6 bulan pada kategori laptop gaming.
* **Soal 2 — Simulasi Perilaku & Hierarki Objek (`soal2`):** Mendemonstrasikan urutan pemanggilan constructor pewarisan, pengikatan method dinamis saat makan/bersuara, validasi tipe objek dengan `instanceof` sebelum konversi tipe, dan ilustrasi pewarisan geometri bangun datar.
* **Soal 3 — Kalkulator Koordinat & Segmen Garis (`soal3`):** Menghitung jarak Euclidean antar dua titik koordinat pada bidang Kartesius serta membentuk segmen garis yang terlindungi dari modifikasi referensi objek luar (*defensive copy*).
* **Soal 4 — Sistem Keranjang Toko Digital (`soal4`):** Mengelola transaksi pembelian berbagai kategori produk (fisik dengan ongkos kirim per kg, digital dengan diskon 10%, dan langganan dengan diskon 20% untuk durasi minimal 12 bulan), mencetak struk otomatis, menghitung rincian jumlah per kategori, dan menolak kode produk ganda.

---

## Konsep OOP yang Diterapkan

| Konsep OOP | Lokasi Penerapan | Alasan Pemilihan Konsep |
| :--- | :--- | :--- |
| **Inheritance (`extends`)** | `Laptop`, `Ponsel`, `LaptopGaming` (`soal1`); `ProdukFisik`, `ProdukDigital`, `Langganan` (`soal4`) | Menghindari duplikasi atribut dan perilaku umum dari kelas induk (`Perangkat` dan `Produk`) ke kelas-kelas spesifiknya. |
| **Hak Akses `protected`** | Atribut `harga` pada `Perangkat` (`soal1`) dan `hargaDasar` pada `Produk` (`soal4`) | Mengizinkan subclass melakukan kalkulasi harga promo atau harga akhir secara langsung tanpa membuka akses publik ke luar hierarki kelas. |
| **Constructor Chaining (`super` & `this`)** | `LaptopGaming(...)` memanggil `super(...)` dengan `garansiBulan + 6`; `Garis(x1,y1,x2,y2)` memanggil `this(...)` | Memastikan atribut milik superclass terinisialisasi dan tervalidasi dengan benar serta menghindari penulisan ulang logika constructor. |
| **Method Overriding** | `infoSingkat()` (`soal1`), `suara()` & `luas()` (`soal2`), `hitungHargaAkhir()` & `deskripsi()` (`soal4`) | Memungkinkan setiap subclass memberikan implementasi perhitungan dan tampilan informasi yang spesifik sesuai jenis objeknya. |
| **Method Overloading** | Constructor `Titik()` & `Titik(x, y)` serta `Garis(Titik, Titik)` & `Garis(x1, y1, x2, y2)` (`soal3`) | Memberikan fleksibilitas kepada pengguna kelas untuk menginstansiasi objek baik dari objek `Titik` maupun dari nilai koordinat mentah. |
| **Composition (*has-a*) & Defensive Copy** | `Garis` memiliki dua objek `Titik` (`soal3`); `Keranjang` memiliki `List<Produk>` (`soal4`) | Relasi *has-a* lebih tepat karena garis tersusun dari dua titik dan keranjang menampung banyak produk; *defensive copy* menjaga enkapsulasi agar titik di dalam garis tidak berubah akibat *aliasing*. |
| **Polimorfisme & Safe Downcasting** | `Keranjang.cetakStruk()`, `Keranjang.hitungTotal()`, dan `Keranjang.hitungPerJenis()` (`soal4`) | Mempermudah pemrosesan beragam jenis produk dalam satu koleksi tanpa percabangan tipe untuk perhitungan harga, serta menjamin keamanan konversi tipe saat menghitung kategori menggunakan `instanceof`. |

---

## Struktur Project

```text
Tugas2_Inherit-polymorph-2511/
├── src/
│   ├── soal1/
│   │   ├── Perangkat.java
│   │   ├── Laptop.java
│   │   ├── Ponsel.java
│   │   ├── LaptopGaming.java
│   │   └── TesSoal1.java
│   ├── soal2/
│   │   ├── Hewan.java
│   │   ├── Kucing.java
│   │   ├── A.java
│   │   ├── B.java
│   │   ├── Lingkaran.java
│   │   ├── Titik.java
│   │   └── TesSoal2.java
│   ├── soal3/
│   │   ├── Titik.java
│   │   ├── Garis.java
│   │   └── TesSoal3.java
│   └── soal4/
│       ├── Produk.java
│       ├── ProdukFisik.java
│       ├── ProdukDigital.java
│       ├── Langganan.java
│       ├── Keranjang.java
│       └── TesSoal4.java
├── .gitignore
└── README.md
