<div align="center">

#  Quiz PBO - Pertemuan 12

### Inheritance • Polymorphism • Exception Handling

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![VS Code](https://img.shields.io/badge/VS_Code-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigma-OOP-blue?style=for-the-badge)


</div>

---


- [🐶 Soal 1 - Suara Hewan](#-soal-1---suara-hewan)
- [🚗 Soal 2 - Biaya Parkir](#-soal-2---biaya-parkir)
- [📦 Soal 3 - Jasa Pengiriman](#-soal-3---jasa-pengiriman)
- [🧠 Konsep yang Dipakai](#-konsep-yang-dipakai)
- [▶️ Cara Menjalankan](#️-cara-menjalankan)

---




## 🐶 Soal 1 - Suara Hewan

Program yang menampilkan suara hewan sesuai pilihan pengguna.


| Class | Peran |
|---|---|
| `Hewan` | Class induk dengan method `suara()` |
| `Anjing` | Turunan Hewan, `suara()` menjadi **"Guk guk"** |
| `Kucing` | Turunan Hewan, `suara()` menjadi **"Meong meong"** |
| `Main` | Menu pilihan, variabel `Hewan` diisi objek `Kucing` / `Anjing` |

**🛡️ Exception handling**
- `InputMismatchException` → input bukan angka
- Pilihan selain 1 dan 2 → "Pilihan hewan tidak tersedia."

**🖥️ Contoh output**

```
1. Kucing
2. Anjing
Masukkan pilihan : 2
Hewan yang dipilih : Anjing
Suara hewan : Guk guk
```

---

## 🚗 Soal 2 - Biaya Parkir

Program yang menghitung biaya parkir berdasarkan jenis kendaraan dan lama parkir.



| Kendaraan | Tarif per Jam |
|:---:|:---:|
| 🏍️ Motor | Rp2.000 |
| 🚗 Mobil | Rp5.000 |
| 🚌 Bus | Rp10.000 |

**⚙️ Cara kerja `Main`**
- Memakai `while (true)` supaya program terus mengulang sampai input benar.
- Variabel `Kendaraan` diisi objek sesuai pilihan (**polymorphism**).
- `break` dipakai untuk keluar dari loop setelah struk tampil.

**🛡️ Exception handling**

| Kondisi | Exception |
|---|---|
| Pilihan kendaraan tidak ada | `IllegalArgumentException` |
| Lama parkir ≤ 0 | `IllegalArgumentException` |
| Input bukan angka | `InputMismatchException` (dibersihkan dengan `input.nextLine()`) |
| Selalu dijalankan | Blok `finally` → "Proses pengecekan parkir selesai." |

**🖥️ Contoh output**

```
===== STRUK PARKIR =====
Jenis kendaraan : Motor
Tarif per jam : Rp2000
Lama parkir : 3 jam
Total biaya : Rp6000

Proses pengecekan parkir selesai.
```

---

## 📦 Soal 3 - Jasa Pengiriman

Program yang menghitung biaya pengiriman berdasarkan layanan dan berat barang.


| Layanan | Rumus Biaya |
|:---:|:---:|
| 🚚 Reguler | `berat * 10000` |
| ⚡ Express | `(berat * 20000) + 5000` |

**⚙️ Cara kerja**
- `Pengiriman.hitungBiaya()` bertugas sebagai **validasi**: berat minimal **1 kg** dan maksimal **50 kg**, jika tidak sesuai akan `throw new Exception(...)`.
- `Reguler` dan `Express` memanggil `super.hitungBiaya(berat)` dulu untuk validasi, baru menghitung biaya sesuai rumusnya.
- Atribut dibuat `protected` supaya bisa diakses class turunan.


---

## 🧠 Konsep yang Dipakai

| Konsep | Penjelasan Singkat | Contoh di Kode |
|---|---|---|
| 🧬 **Inheritance** | Class turunan mewarisi class induk | `class Anjing extends Hewan` |
| ✏️ **Overriding** | Method turunan menggantikan method induk | `@Override String suara()` |
| 🎭 **Polymorphism** | Satu variabel induk bisa berisi berbagai objek turunan | `Hewan hewan = new Kucing();` |
| 🛡️ **Exception Handling** | Menangani error supaya program tidak crash | `try`, `catch`, `finally`, `throw`, `throws` |
| 🔒 **Encapsulation** | Pembatasan akses atribut | `protected String namaLayanan;` |

---

