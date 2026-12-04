# ☀️ Kalkulator Perencanaan Panel Surya Rumah

Tugas Algoritma dan Pemrograman – Bahasa Java

Program kalkulator berbasis konsol (CLI) untuk membantu merencanakan pemasangan panel surya (PLTS atap) di rumah.

---

## 📖 Latar Belakang

Energi surya merupakan salah satu sumber energi terbarukan yang paling potensial di Indonesia karena negara ini berada di garis khatulistiwa dan menerima sinar matahari hampir sepanjang tahun. Pembangkit Listrik Tenaga Surya (PLTS) atap kini banyak dipertimbangkan oleh pemilik rumah untuk menekan tagihan listrik sekaligus mengurangi ketergantungan pada energi fosil.

Namun, sebelum memasang panel surya, pemilik rumah perlu merencanakannya dengan tepat. Mereka perlu mengetahui berapa energi yang dipakai setiap hari, berapa jumlah panel yang dibutuhkan, berapa kapasitas baterai untuk menyimpan energi, serta berapa lama biaya investasi akan kembali. Tanpa perhitungan yang benar, sistem yang dipasang bisa terlalu kecil sehingga tidak mencukupi, atau terlalu besar sehingga biayanya sia-sia.

Berdasarkan permasalahan tersebut, dibuatlah program **Kalkulator Perencanaan Panel Surya Rumah** menggunakan bahasa pemrograman Java.

---

## ✨ Fitur

1. **Kebutuhan energi harian** – berdasarkan daya beban dan lama pemakaian.
2. **Jumlah panel surya** – berdasarkan kebutuhan energi, daya panel, jam sinar matahari puncak, dan efisiensi sistem.
3. **Kapasitas baterai** – berdasarkan energi, hari otonomi, DoD, dan tegangan.
4. **Penghematan biaya dan balik modal** – estimasi hemat per hari/bulan/tahun dan lama balik modal.
5. **Informasi program** – versi, fitur, dan rumus perhitungan.
6. **Menu interaktif** – pengguna bebas memilih perhitungan sesuai kebutuhan.

### Validasi Input

- Input harus berupa angka
- Tidak boleh negatif
- Tidak boleh melebihi batas maksimum
- Persentase tidak boleh lebih dari 100
- Nilai pembagi tidak boleh nol (menghindari kesalahan perhitungan)

---

## 📐 Rumus yang Digunakan

| Perhitungan | Rumus |
|---|---|
| Energi harian | `E harian = Daya (W) × Jam / 1000` (kWh) |
| Energi bulanan | `E bulanan = E harian × 30` |
| Produksi satu panel | `Produksi = (Wp / 1000) × Jam puncak × Efisiensi` |
| Jumlah panel | `Jumlah = E / Produksi` (dibulatkan ke atas) |
| Total kapasitas | `kWp = Jumlah panel × Wp / 1000` |
| Kapasitas baterai (kWh) | `Kapasitas = E × Hari otonomi / DoD` |
| Kapasitas baterai (Ah) | `Ah = Kapasitas × 1000 / Tegangan` |
| Penghematan per hari | `Produksi × Tarif` |
| Penghematan per bulan / tahun | `× 30` / `× 365` |
| Balik modal | `Investasi / Penghematan per tahun` |

### Kategori & Penilaian

| Perhitungan | Kondisi | Hasil |
|---|---|---|
| Kategori beban | < 3 kWh | Kecil |
| | 3 – 8 kWh | Sedang |
| | > 8 kWh | Besar |
| Skala sistem | < 3 kWp | Kecil |
| | 3 – 6 kWp | Menengah |
| | > 6 kWp | Besar |
| Penilaian investasi | ≤ 6 tahun | Sangat layak |
| | ≤ 10 tahun | Layak |
| | > 10 tahun | Kurang layak |

---

## 🧠 Algoritma

### 1. Program Utama

1. Mulai.
2. Inisialisasi `Scanner` untuk menerima input pengguna.
3. Tampilkan header dan menu utama kalkulator perencanaan panel surya rumah.
4. Masukkan pilihan menu dari 1 sampai 6.
5. Periksa apakah input berupa bilangan bulat.
6. Jika input bukan angka, tampilkan pesan kesalahan dan minta pengguna memasukkan pilihan kembali.
7. Jika input berupa angka, proses pilihan menggunakan percabangan:
   - Pilihan 1: Menghitung kebutuhan energi harian.
   - Pilihan 2: Menghitung jumlah panel surya.
   - Pilihan 3: Menghitung kapasitas baterai.
   - Pilihan 4: Menghitung penghematan dan balik modal.
   - Pilihan 5: Menampilkan informasi program.
   - Pilihan 6: Keluar dari program.
   - Pilihan lainnya: Tampilkan pesan pilihan tidak tersedia.
8. Jika pilihan bukan 6, tampilkan perintah untuk menekan ENTER.
9. Kembali ke menu utama.
10. Ulangi proses sampai pengguna memilih menu 6.
11. Selesai.

### 2. Menghitung Kebutuhan Energi Harian (Menu 1)

1. Mulai.
2. Masukkan total daya beban listrik (Watt).
3. Masukkan lama pemakaian per hari (jam).
4. Validasi input agar berupa angka, tidak negatif, tidak nol, dan lama pemakaian tidak lebih dari 24 jam.
5. Hitung energi harian: `E harian = Daya × Jam / 1000`.
6. Hitung energi bulanan: `E bulanan = E harian × 30`.
7. Tentukan kategori beban:
   - Kurang dari 3 kWh: kecil.
   - Kurang dari atau sama dengan 8 kWh: sedang.
   - Lebih dari 8 kWh: besar.
8. Tampilkan energi harian, energi bulanan, dan kategori beban.
9. Kembali ke menu utama.
10. Selesai.

### 3. Menghitung Jumlah Panel Surya (Menu 2)

1. Mulai.
2. Masukkan kebutuhan energi (kWh/hari).
3. Masukkan daya satu panel (Wp).
4. Masukkan jam sinar matahari puncak per hari.
5. Masukkan efisiensi sistem (%).
6. Validasi input. Jam puncak maksimal 12 jam dan efisiensi maksimal 100%.
7. Hitung produksi satu panel: `Produksi = (Wp / 1000) × Jam puncak × Efisiensi`.
8. Hitung jumlah panel: `Jumlah = E / Produksi`, lalu dibulatkan ke atas.
9. Hitung total kapasitas: `kWp = Jumlah panel × Wp / 1000`.
10. Tentukan skala sistem:
    - Kurang dari 3 kWp: skala kecil.
    - Kurang dari atau sama dengan 6 kWp: skala menengah.
    - Lebih dari 6 kWp: skala besar.
11. Tampilkan produksi satu panel, jumlah panel, total kapasitas, dan skala sistem.
12. Kembali ke menu utama.
13. Selesai.

### 4. Menghitung Kapasitas Baterai (Menu 3)

1. Mulai.
2. Masukkan energi yang disimpan (kWh/hari).
3. Masukkan hari otonomi (1–7 hari).
4. Masukkan kedalaman pengosongan atau DoD (%).
5. Masukkan tegangan baterai (Volt).
6. Validasi seluruh input.
7. Hitung kapasitas baterai (kWh): `Kapasitas = E × Hari otonomi / DoD`.
8. Hitung kapasitas baterai (Ah): `Ah = Kapasitas × 1000 / Tegangan`.
9. Tampilkan kapasitas baterai dalam kWh dan Ah.
10. Kembali ke menu utama.
11. Selesai.

### 5. Menghitung Penghematan dan Balik Modal (Menu 4)

1. Mulai.
2. Masukkan produksi energi (kWh/hari).
3. Masukkan tarif listrik (Rp/kWh).
4. Masukkan biaya investasi (Rp).
5. Validasi input. Seluruh nilai tidak boleh nol agar pembagian aman.
6. Hitung penghematan per hari = `Produksi × Tarif`.
7. Hitung penghematan per bulan (× 30) dan per tahun (× 365).
8. Hitung balik modal = `Investasi / Penghematan per tahun`.
9. Tentukan penilaian investasi:
   - Kurang dari atau sama dengan 6 tahun: sangat layak.
   - Kurang dari atau sama dengan 10 tahun: layak.
   - Lebih dari 10 tahun: kurang layak.
10. Tampilkan penghematan, lama balik modal, dan penilaian.
11. Kembali ke menu utama.
12. Selesai.

### 6. Informasi Program (Menu 5)

1. Mulai.
2. Tampilkan nama program.
3. Tampilkan versi program.
4. Tampilkan bahasa pemrograman.
5. Tampilkan informasi pembuat dan tanggal rilis.
6. Tampilkan daftar fitur program.
7. Tampilkan rumus-rumus perhitungan.
8. Kembali ke menu utama.
9. Selesai.

### 7. Keluar (Menu 6)

1. Mulai.
2. Tampilkan pesan terima kasih.
3. Tutup `Scanner`.
4. Selesai.

---

## 🔀 Flowchart

````mermaid
flowchart TD
    A([MULAI]) --> B[Tampilkan header dan menu utama]
    B --> C[/Masukkan pilihan menu 1 sampai 6/]
    C --> D1{Pilihan = 1?}

    D1 -- Ya --> P1["INPUT: daya beban (W) dan lama pemakaian (jam)<br/>PROSES: E = Daya × Jam / 1000<br/>OUTPUT: energi harian, bulanan, kategori"]
    D1 -- Tidak --> D2{Pilihan = 2?}

    D2 -- Ya --> P2["INPUT: energi, daya panel, jam puncak, efisiensi<br/>PROSES: jumlah panel = E / produksi 1 panel (dibulatkan ke atas)<br/>OUTPUT: jumlah panel dan total kWp"]
    D2 -- Tidak --> D3{Pilihan = 3?}

    D3 -- Ya --> P3["INPUT: energi, hari otonomi, DoD, tegangan<br/>PROSES: kapasitas = E × hari / DoD<br/>OUTPUT: kapasitas baterai (kWh dan Ah)"]
    D3 -- Tidak --> D4{Pilihan = 4?}

    D4 -- Ya --> P4["INPUT: produksi, tarif, biaya investasi<br/>PROSES: balik modal = investasi / hemat per tahun<br/>OUTPUT: penghematan dan balik modal"]
    D4 -- Tidak --> D5{Pilihan = 5?}

    D5 -- Ya --> P5[OUTPUT: tampilkan informasi program]
    D5 -- Tidak --> D6{Pilihan = 6?}

    D6 -- Ya --> P6[OUTPUT: tampilkan pesan terima kasih]
    D6 -- Tidak --> P7[OUTPUT: tampilkan pesan pilihan tidak tersedia]

    P1 --> R[Kembali ke menu utama]
    P2 --> R
    P3 --> R
    P4 --> R
    P5 --> R
    P7 --> R
    R -- Kembali ke menu --> B

    P6 --> Z([SELESAI])
````

---

## 🚀 Cara Menjalankan

````bash
# Compile
javac Main.java

# Jalankan
java Main
````

> Sesuaikan nama file (`Main.java`) dengan nama file/kelas utama pada project kamu.

---

## 🛠️ Teknologi

- Bahasa: **Java**
- Antarmuka: Konsol (CLI) dengan `Scanner`

---

## 👤 Pembuat

- Nama: _Muhammad Gemilang_
- NIM: _2609076049_
- Mata Kuliah: Algoritma dan Pemrograman
````
````

Salin isi di dalam blok di atas (tanpa baris pembuka ````markdown dan penutup ````) ke file `README.md` di repo kamu.
