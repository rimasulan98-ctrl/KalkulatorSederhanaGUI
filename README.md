# Kalkulator Sederhana GUI (Java Swing)

Aplikasi desktop kalkulator sederhana berbasis **Java Swing** untuk melakukan operasi penjumlahan dan pengurangan bilangan bulat maupun desimal (positif dan negatif). Proyek ini dibuat untuk memenuhi tugas **Latihan/Eksplorasi Materi Graphical User Interface pada Java**.

## Identitas Mahasiswa
* **Nama:** Tri Pilari Utama Sulan
* **NIM:** F1D02510094
* **Kelas:** D

---

## 5 Komponen Utama GUI yang Digunakan

Sesuai ketentuan tugas eksplorasi GUI Java, aplikasi ini menerapkan kelima komponen utama berikut:

### 1. Top-level Container Class
* **`javax.swing.JFrame`**: Berfungsi sebagai jendela utama aplikasi (`frame = new JFrame("Kalkulator Sederhana")`) yang menampung seluruh wadah perantara dan komponen antarmuka.

### 2. Intermediate Container Class
* **`javax.swing.JPanel`**: Digunakan untuk mengelompokkan komponen-komponen kecil secara terstruktur sebelum dimasukkan ke dalam `JFrame`:
  * `panelInput`: Menampung label keterangan dan kolom input angka.
  * `panelAksi`: Menampung tombol operasi (`+`, `-`) dan label penampil hasil.

### 3. Atomic Component Class
Komponen dasar yang berinteraksi langsung dengan pengguna:
* **`javax.swing.JLabel`**: Menampilkan teks penunjuk (`"Angka 1:"`, `"Angka 2:"`) serta menampilkan hasil perhitungan (`lblHasil`).
* **`javax.swing.JTextField`**: Kolom input teks (`txtAngka1` dan `txtAngka2`) untuk menerima masukan angka dari pengguna.
* **`javax.swing.JButton`**: Tombol eksekusi operasi aritmatika (`btnTambah` untuk `+` dan `btnKurang` untuk `-`).

### 4. Layout Classes (3 Layout Manager)
Mengombinasikan 3 kelas tata letak untuk mengatur posisi komponen agar rapi dan proporsional:
* **`java.awt.BorderLayout`**: Diterapkan pada `JFrame` untuk membagi area jendela menjadi bagian tengah (`CENTER` untuk `panelInput`) dan bagian bawah (`SOUTH` untuk `panelAksi`).
* **`java.awt.GridLayout`**: Diterapkan pada `panelInput` (`new GridLayout(2, 2, 8, 8)`) untuk menyusun label dan kolom input dalam bentuk grid 2 baris × 2 kolom.
* **`java.awt.FlowLayout`**: Diterapkan pada `panelAksi` (`new FlowLayout(FlowLayout.CENTER, 12, 8)`) untuk menyusun tombol tambah, tombol kurang, dan label hasil secara sejajar di tengah.

### 5. Event Listener (Interface & Adapter Class)
Menangani interaksi pengguna (klik tombol dan pengetikan keyboard):
* **`java.awt.event.ActionListener` (Interface)**: Diimplementasikan pada class utama dengan meng-override method `actionPerformed(ActionEvent e)` untuk memproses perhitungan penjumlahan dan pengurangan saat tombol `+` atau `-` diklik.
* **`java.awt.event.KeyAdapter` (Adapter Class)**: Menggunakan *anonymous inner class* dengan meng-override method `keyTyped(KeyEvent e)` untuk memvalidasi input keyboard sehingga pengguna hanya dapat mengetikkan digit angka, satu tanda titik desimal (`.`), dan tanda minus (`-`) di awal angka.

---

## Screenshot Hasil Aplikasi

![Tampilan Aplikasi Kalkulator Sederhana GUI](Screenshot/hasil-kalkulator.png)