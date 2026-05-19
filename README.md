# Tugas 8: Hashing dalam Struktur Data (Hash Table)

Repositori ini berisi implementasi mandiri struktur data **Hash Table** menggunakan dua bahasa pemrograman: **Python** dan **Java**. Program ini dirancang khusus untuk menyimpan himpunan data numerik secara efisien dengan menangani masalah tabrakan data (*collision*) memanfaatkan teknik **Separate Chaining**.

---

## 📌 Fitur Utama Sistem
1. **INPUT DATA**: Menambahkan angka baru ke dalam tabel. Sistem bertindak sebagai himpunan (*set*), sehingga data yang duplikat akan otomatis ditolak.
2. **HAPUS DATA**: Menghapus angka tertentu dari tabel tanpa merusak indeks atau rantai data lainnya.
3. **CARI DATA**: Memverifikasi keberadaan suatu angka di dalam tabel dengan tingkat efisiensi tinggi.

---

## ⚙️ Arsitektur & Keputusan Desain

### 1. Penanganan Tabrakan: Separate Chaining
Proyek ini memilih **Separate Chaining** dibanding *Open Addressing* (seperti *Linear Probing*). Alasan utamanya adalah keharusan untuk mengakomodasi fitur **HAPUS DATA**. Pada *Open Addressing*, menghapus elemen memerlukan penanda khusus (*tombstone*) agar jalur pencarian (*probing path*) tidak terputus, yang sering kali rentan memicu degradasi performa. *Separate Chaining* menggunakan struktur berantai (linked-list) di setiap indeks (*bucket*), sehingga operasi penghapusan dapat dilakukan secara independen tanpa mengganggu stabilitas data lain.

### 2. Ukuran Tabel & Load Factor
Ukuran awal *hash table* ditetapkan sebesar **150**. Berdasarkan standar struktur data, *load factor* (rasio $\alpha = \frac{N}{\text{Size}}$) wajib dijaga di bawah **0.75** untuk menjamin kompleksitas waktu operasi tetap mendekati konstan $O(1)$. Dengan memuat 100 data acak di awal, *load factor* berada pada angka $\approx 0.66$, sebuah titik ekuilibrium yang optimal antara konsumsi memori dan kecepatan pencarian.

### 3. Decoupling Data (Membaca File Eksternal)
Untuk memastikan transparansi, keadilan pengujian, dan prinsip *separation of concerns*, 100 data angka acak tidak di-*hardcode* di dalam *source code*. Data dipisahkan ke dalam file eksternal (`data_100.txt`). Hal ini membuktikan secara empiris bahwa implementasi Python dan Java mengolah *dataset* yang 100% identik.

---

## 📂 Struktur Repositori
* 📄 `data_100.txt` : File teks berisi 100 angka acak unik (satu angka per baris) yang dibaca oleh program sebagai state awal.
* 🐍 `main.py` : Implementasi Hash Table menggunakan bahasa Python.
* ☕ `HashTableApp.java` : Implementasi Hash Table menggunakan bahasa Java.

---

## 🚀 Panduan Menjalankan Program

### ⚠️ Prasyarat Kritis (Baca Sebelum Eksekusi)
* **Integritas Pathing**: Pastikan file `data_100.txt` berada di **direktori (folder) yang persis sama** dengan file kode program saat Anda mengeksekusinya di terminal. Jika tidak, mekanisme perlindungan program akan memicu peringatan *FileNotFound* dan menghentikan eksekusi secara paksa.
* **Limitasi Integer (Java)**: Program Java menggunakan tipe data `int` (32-bit *signed integer*). Anda dilarang memasukkan input angka yang melampaui **2.147.483.647** (2,14 Miliar). Menginput nominal di atas batas arsitektur memori ini akan langsung ditangkap oleh *Exception Handling* sebagai input tidak valid.

### A. Eksekusi Versi Python
1. Buka terminal atau *command prompt* dan arahkan ke direktori proyek.
2. Jalankan perintah kompilasi (pastikan Python 3.x telah terinstal):
   ```bash
   python main.py