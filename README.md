


# TP4 DPBO - Aplikasi Manajemen Data Person / Masyarakat

> Saya Salman Ghiffari dengan NIM 2509646 mengerjakan TP 4
dalam mata kuliah DPBO untuk keberkahanNya maka saya
tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin

Aplikasi GUI berbasis Java Swing untuk mengelola data masyarakat/person dengan fitur operasional **CRUD (Create, Read, Update, Delete)** secara interaktif.

---

## 📌 Desain & Fungsi Program

Aplikasi ini dikembangkan menggunakan komponen **Java Swing** (`PeopleMenu.form` & `PeopleMenu.java`) dengan rincian komponen sebagai berikut:

* **Form Input Data**:
  * `ID` (`JTextField`) - Input nomor identitas unik.
  * `Nama` (`JTextField`) - Input nama lengkap.
  * `Tahun Lahir` (`JTextField`) - Input tahun kelahiran.
  * `Kategori` (`JComboBox`) - Pilihan grup (Masyarakat Umum, Pelajar / Mahasiswa, PNS / TNI / Polri, Wiraswasta).
  * `Jenis Kelamin` (`JComboBox`) - Pilihan jenis kelamin (Laki-Laki, Perempuan).

* **Komponen Aksi (Tombol)**:
  * **Add / Update (`addUpdateButton`)**: Tombol dinamis. Berfungsi sebagai **Add** saat tidak ada baris tabel yang dipilih, dan otomatis berubah menjadi **Update** saat pengguna memilih baris pada tabel.
  * **Delete (`deleteButton`)**: Menghapus data terpilih dari tabel dilengkapi dengan **Confirmation Prompt** (Dialog Konfirmasi).
  * **Cancel (`cancelButton`)**: Mengosongkan seluruh kolom input form dan membatalkan seleksi baris tabel.

* **Tabel Data (`personTable`)**:
  * Menggunakan `DefaultTableModel` non-editable untuk menampilkan seluruh data.
  * Dilengkapi `ListSelectionListener` untuk mendeteksi klik baris dan memindahkan data ke form input secara otomatis.

---

## 🔄 Penjelasan Alur Kerja Program (CRUD)

1. **Create (Tambah Data)**:
   * Pengguna mengisi seluruh kolom form input.
   * Menekan tombol **Add**. Program memvalidasi input, lalu menambahkan data sebagai baris baru di tabel.

2. **Read (Tampil & Pilih Data)**:
   * Seluruh data yang dimasukkan akan dirender pada `JTable`.
   * Saat baris pada tabel diklik, data dipindahkan secara otomatis ke form input dan label tombol berubah dari **Add** menjadi **Update**.

3. **Update (Perbarui Data)**:
   * Pengguna memilih baris yang ingin diubah.
   * Mengubah isi data pada form input lalu menekan tombol **Update**.
   * Data pada baris tabel diperbarui dan form di-reset ke status awal.

4. **Delete (Hapus Data)**:
   * Pengguna memilih baris data pada tabel lalu menekan tombol **Delete**.
   * Pop-up dialog konfirmasi dimunculkan (*"Apakah kamu yakin ingin menghapus data ini?"*). Data dihapus dari tabel jika pengguna memilih **Yes**.

---

## 🎥 Dokumentasi Video Demo

Berikut adalah demonstrasi pengujian seluruh fungsi operasional CRUD pada aplikasi:

<video src="Dokumentasi/VideoDemo.mp4" controls width="100%"></video>

---
