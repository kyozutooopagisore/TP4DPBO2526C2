
# README — Tugas Praktikum 3 (TP3)
## Sistem Manajemen Transaksi Tiket Pesawat

---

## 1. Janji

> Saya Salman Ghiffari dengan NIM 2509646 mengerjakan TP 3
dalam mata kuliah DPBO untuk keberkahanNya maka saya
tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin


---

## 2. Desain Diagram Program

Diagram kelas berikut menggambarkan struktur kelas beserta hubungan **Composition**, **Inheritance**, dan **Aggregation** pada sistem manajemen tiket pesawat:

---
classDiagram
    class Penumpang {
        - string nama
        - string nomorPaspor
        - string nomorTelepon
        + Penumpang()
        + Penumpang(string nama, string nomorPaspor, string nomorTelepon)
        + getNama() string
        + setNama(string nama) void
        + getNomorPaspor() string
        + setNomorPaspor(string paspor) void
        + getNomorTelepon() string
        + setNomorTelepon(string hp) void
        + cetakInfo() void
    }

    class TiketPesawat {
        <<abstract>>
        # string idTiket
        # string kodePenerbangan
        # string kotaAsal
        # string kotaTujuan
        # double hargaDasar
        # Penumpang penumpang
        + TiketPesawat(string id, string kode, string asal, string tujuan, double harga, Penumpang p)
        + getIdTiket() string
        + setIdTiket(string id) void
        + getKodePenerbangan() string
        + setKodePenerbangan(string kode) void
        + getKotaAsal() string
        + setKotaAsal(string asal) void
        + getKotaTujuan() string
        + setKotaTujuan(string tujuan) void
        + getHargaDasar() double
        + setHargaDasar(double harga) void
        + getPenumpang() Penumpang
        + setPenumpang(Penumpang p) void
        + hitungHargaTotal()* double
        + cetakRincian()* void
    }

    class TiketEkonomi {
        - int kuotaBagasi
        - string nomorKursi
        - bool opsiMakanan
        + TiketEkonomi(string id, string kode, string asal, string tujuan, double harga, Penumpang p, int bagasi, string kursi, bool makanan)
        + getKuotaBagasi() int
        + setKuotaBagasi(int bagasi) void
        + getNomorKursi() string
        + setNomorKursi(string kursi) void
        + getOpsiMakanan() bool
        + setOpsiMakanan(bool opsi) void
        + hitungHargaTotal() double
        + cetakRincian() void
    }

    class TiketBisnis {
        - bool aksesLounge
        - string nomorKursi
        - string menuGourmet
        + TiketBisnis(string id, string kode, string asal, string tujuan, double harga, Penumpang p, bool lounge, string kursi, string menu)
        + getAksesLounge() bool
        + setAksesLounge(bool akses) void
        + getNomorKursi() string
        + setNomorKursi(string kursi) void
        + getMenuGourmet() string
        + setMenuGourmet(string menu) void
        + hitungHargaTotal() double
        + cetakRincian() void
    }

    class TiketFirstClass {
        - bool layananLimo
        - string nomorSuite
        - bool layananButler
        + TiketFirstClass(string id, string kode, string asal, string tujuan, double harga, Penumpang p, bool limo, string suite, bool butler)
        + getLayananLimo() bool
        + setLayananLimo(bool limo) void
        + getNomorSuite() string
        + setNomorSuite(string suite) void
        + getLayananButler() bool
        + setLayananButler(bool butler) void
        + hitungHargaTotal() double
        + cetakRincian() void
    }

    class AgenTiket {
        - string namaAgen
        - vector~TiketPesawat*~ daftarTiket
        + AgenTiket(string nama)
        + ~AgenTiket()
        + getNamaAgen() string
        + setNamaAgen(string nama) void
        + tambahTiket(TiketPesawat* tiket) void
        + tampilkanSemuaTiket() void
    }

    TiketPesawat *-- Penumpang : Composition
    TiketPesawat <|-- TiketEkonomi : Inheritance
    TiketPesawat <|-- TiketBisnis : Inheritance
    TiketPesawat <|-- TiketFirstClass : Inheritance
    AgenTiket "1" o-- "*" TiketPesawat : Aggregation


  ---

## 3. Penjelasan Atribut dan Method Setiap Kelas

### A. Kelas `Penumpang`
Kelas ini menyimpan data identitas penumpang yang melakukan pemesanan tiket penerbangan.

**Atribut:**
* `nama` (`string`, `private`): Menyimpan nama lengkap penumpang.
* `nomorPaspor` (`string`, `private`): Menyimpan nomor identitas paspor penumpang.
* `nomorTelepon` (`string`, `private`): Menyimpan nomor telepon pemesan.

**Method:**
* `Penumpang()`: Konstruktor dasar untuk inisialisasi awal.
* `Penumpang(string nama, string nomorPaspor, string nomorTelepon)`: Konstruktor bertarameter untuk mengisi data identitas secara langsung.
* `getNama()` / `setNama(string nama)`: Accessor dan mutator untuk atribut `nama`.
* `getNomorPaspor()` / `setNomorPaspor(string paspor)`: Accessor dan mutator untuk atribut `nomorPaspor`.
* `getNomorTelepon()` / `setNomorTelepon(string hp)`: Accessor dan mutator untuk atribut `nomorTelepon`.
* `cetakInfo()`: Menampilkan detail identitas penumpang ke layar konsol.

---

### B. Kelas `TiketPesawat` (Abstract Class)
Kelas dasar abstrak yang mendefinisikan atribut dan perilaku umum seluruh jenis tiket.

**Atribut:**
* `idTiket` (`string`, `protected`): Kode unik transaksi tiket.
* `kodePenerbangan` (`string`, `protected`): Kode penerbangan maskapai.
* `kotaAsal` (`string`, `protected`): Kota lokasi keberangkatan.
* `kotaTujuan` (`string`, `protected`): Kota lokasi tujuan penerbangan.
* `hargaDasar` (`double`, `protected`): Tarif penerbangan dasar sebelum fasilitas tambahan.
* `penumpang` (`Penumpang`, `protected`): Objek identitas penumpang pemesan tiket.

**Method:**
* `TiketPesawat(string id, string kode, string asal, string tujuan, double harga, Penumpang p)`: Konstruktor inisialisasi properti umum tiket.
* Getter dan Setter seluruh atribut `protected`: Accessor dan mutator untuk `idTiket`, `kodePenerbangan`, `kotaAsal`, `kotaTujuan`, `hargaDasar`, dan `penumpang`.
* `hitungHargaTotal()` (`pure virtual` / `abstract`): Method abstrak perhitungan harga akhir yang wajib diimplementasikan oleh kelas turunan.
* `cetakRincian()` (`pure virtual` / `abstract`): Method abstrak penampil rincian tiket yang wajib diimplementasikan oleh kelas turunan.

---

### C. Kelas `TiketEkonomi` (Turunan `TiketPesawat`)
Kelas turunan yang merepresentasikan tiket penerbangan kelas ekonomi.

**Atribut:**
* `kuotaBagasi` (`int`, `private`): Batas kapasitas bagasi penumpang dalam kilogram.
* `nomorKursi` (`string`, `private`): Kode tempat duduk kelas ekonomi.
* `opsiMakanan` (`bool`, `private`): Penanda pemesanan fasilitas makanan di pesawat.

**Method:**
* `TiketEkonomi(...)`: Konstruktor untuk menginisialisasi atribut induk dan atribut spesifik ekonomi.
* Getter dan Setter atribut spesifik: Accessor dan mutator untuk `kuotaBagasi`, `nomorKursi`, dan `opsiMakanan`.
* `hitungHargaTotal()` (`override`): Menghitung harga dasar ditambah biaya kelebihan bagasi dan fasilitas makanan.
* `cetakRincian()` (`override`): Menampilkan rincian tiket kelas ekonomi secara lengkap ke layar.

---

### D. Kelas `TiketBisnis` (Turunan `TiketPesawat`)
Kelas turunan yang merepresentasikan tiket penerbangan kelas bisnis.

**Atribut:**
* `aksesLounge` (`bool`, `private`): Penanda hak akses ke lounge eksklusif bandara.
* `nomorKursi` (`string`, `private`): Kode tempat duduk kelas bisnis.
* `menuGourmet` (`string`, `private`): Nama pilihan hidangan khusus.

**Method:**
* `TiketBisnis(...)`: Konstruktor untuk menginisialisasi atribut induk dan atribut spesifik bisnis.
* Getter dan Setter atribut spesifik: Accessor dan mutator untuk `aksesLounge`, `nomorKursi`, dan `menuGourmet`.
* `hitungHargaTotal()` (`override`): Menghitung harga dasar ditambah biaya akses lounge dan layanan bisnis.
* `cetakRincian()` (`override`): Menampilkan rincian tiket kelas bisnis secara lengkap ke layar.

---

### E. Kelas `TiketFirstClass` (Turunan `TiketPesawat`)
Kelas turunan yang merepresentasikan tiket penerbangan kelas utama.

**Atribut:**
* `layananLimo` (`bool`, `private`): Penanda fasilitas antar-jemput mobil limosin.
* `nomorSuite` (`string`, `private`): Kode nomor ruang pribadi suite.
* `layananButler` (`bool`, `private`): Penanda fasilitas asisten pribadi selama penerbangan.

**Method:**
* `TiketFirstClass(...)`: Konstruktor untuk menginisialisasi atribut induk dan atribut spesifik kelas utama.
* Getter dan Setter atribut spesifik: Accessor dan mutator untuk `layananLimo`, `nomorSuite`, dan `layananButler`.
* `hitungHargaTotal()` (`override`): Menghitung harga dasar ditambah biaya fasilitas limosin, asisten pribadi, dan tarif kemewahan.
* `cetakRincian()` (`override`): Menampilkan rincian tiket kelas utama secara lengkap ke layar.

---

### F. Kelas `AgenTiket`
Kelas pengelola seluruh transaksi koleksi tiket pada agen perjalanan.

**Atribut:**
* `namaAgen` (`string`, `private`): Nama entitas bisnis agen tiket.
* `daftarTiket` (`vector<TiketPesawat*>`, `private`): Kontainer penyimpan daftar pointer objek tiket.

**Method:**
* `AgenTiket(string nama)`: Konstruktor penentu nama agen.
* `~AgenTiket()`: Destruktor untuk membebaskan alokasi memori dinamis objek tiket.
* `getNamaAgen()` / `setNamaAgen(string nama)`: Accessor dan mutator untuk nama agen.
* `tambahTiket(TiketPesawat* tiket)`: Memasukkan objek tiket baru ke dalam kontainer daftar tiket.
* `tampilkanSemuaTiket()`: Mengiterasi seluruh daftar tiket dan memanggil `cetakRincian()` pada setiap objek secara polimorfik.

---

## 4. Penjelasan Alur Program

Alur eksekusi program sistem manajemen tiket pesawat berlangsung secara berurutan dengan tahapan berikut:

1. **Inisialisasi Agen Tiket**
   Program dimulai dengan menginstansiasi objek `AgenTiket` (misalnya `"Garuda Travel Agency"`). Objek ini berfungsi sebagai pengelola utama seluruh koleksi transaksi tiket penerbangan.

2. **Pengecekan Kondisi Awal Transaksi**
   Program memanggil method `tampilkanSemuaTiket()` pada objek agen saat daftar transaksi masih kosong. Tahap ini bertujuan memverifikasi bahwa kontainer penampung belum memuat data serta menampilkan pesan konfirmasi kondisi awal.

3. **Instansiasi Data Penumpang**
   Program membuat beberapa objek `Penumpang` secara independen dengan memasukkan parameter nama lengkap, nomor paspor, dan nomor telepon melalui konstruktor.

4. **Instansiasi Objek Tiket Spesifik**
   Program membuat objek dari masing-masing kelas turunan `TiketPesawat` dengan menghubungkan objek `Penumpang` yang telah dibuat:
   * **`TiketEkonomi`**: Mengonstruksi data penerbangan dasar, objek penumpang, serta kustomisasi atribut ekonomi (kuota bagasi, nomor kursi, dan opsi makanan).
   * **`TiketBisnis`**: Mengonstruksi data penerbangan dasar, objek penumpang, serta kustomisasi atribut bisnis (akses lounge VIP, nomor kursi, dan menu gourmet).
   * **`TiketFirstClass`**: Mengonstruksi data penerbangan dasar, objek penumpang, serta kustomisasi atribut *first class* (layanan limosin, nomor *suite*, dan layanan *butler*).

5. **Penambahan Tiket ke Agen**
   Setiap objek tiket yang telah diinstansiasi dimasukkan ke dalam daftar transaksi `AgenTiket` melalui pemanggilan method `tambahTiket()`. Objek tiket disimpan ke dalam kontainer dinamis agen.

6. **Pemrosesan dan Pencetakan Laporan Akhir**
   Program memanggil kembali method `tampilkanSemuaTiket()` pada objek agen untuk memproses seluruh data transaksi:
   * Agen melakukan iterasi pada seluruh koleksi tiket yang tersimpan.
   * Pada setiap iterasi, method `hitungHargaTotal()` dipanggil untuk mengkalkulasi harga akhir berdasarkan tarif dasar dan tambahan biaya fasilitas spesifik.
   * Method `cetakRincian()` dieksekusi secara polimorfik untuk menampilkan seluruh detail penerbangan, identitas penumpang, kustomisasi fasilitas, dan total harga ke konsol.
