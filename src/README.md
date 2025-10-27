# 🎮 Rental PlayStation App

Aplikasi Java sederhana untuk sistem penyewaan PlayStation.
Dibuat sebagai implementasi Modul 3 – *Modern Programming Environment and Documentation Style*.

---

## 📘 Deskripsi
Program ini memungkinkan pengguna untuk memilih jenis PlayStation dan lama waktu sewa, kemudian sistem akan menampilkan total harga serta nota penyewaan.

---

## ⚙️ Fitur
- Pilihan tipe PS (PS4 & PS5)
- Input lama sewa (jam)
- Perhitungan total harga otomatis
- Menampilkan nota penyewaan
- Dokumentasi JavaDoc
- Dikelola menggunakan Git & Branching

---

## 💻 Cara Menjalankan
1. Buka proyek di **IntelliJ IDEA** atau **VS Code**
2. Jalankan file `MainRental.java`
3. Masukkan:
    - Nama pelanggan
    - Pilihan PS
    - Lama sewa
4. Lihat hasil nota di konsol

---

## 🧩 Dokumentasi
Untuk membuat dokumentasi otomatis:
```bash
javadoc -d doc -sourcepath src MainRental.java PlayStation.java Sewa.java
