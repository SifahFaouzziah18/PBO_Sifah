## Soal 1 — Tebak Output (try, catch, finally)
Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris "B" ikut tercetak atau tidak beserta alasannya.
``` java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```
```
A
C
D
E
```
### Jawaban: 
Output Program yang muncul pada konsol:
A
C
D
E

## Apakah baris "B" ikut tercetak atau tidak beserta alasannya.
Baris System.out.println("B"); tidak tercetak. Array angka hanya memiliki indeks 0, 1, dan 2 (panjangnya 3). Saat program mengeksekusi angka[3], Java langsung melempar ArrayIndexOutOfBoundsException dan segera melompat keluar dari blok try menuju blok catch yang sesuai. Karena itu, sisa pernyataan di dalam blok try setelah baris yang error dilewati. Setelah blok catch mencetak "C", blok finally mencetak "D", lalu eksekusi berlanjut ke pernyataan setelah try-catch-finally untuk mencetak "E".

## Soal 2 — Identifikasi Jenis Exception
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

1. int hasil = 15 / 0;
2. String nama = null; System.out.println(nama.length());
3. int nilai = Integer.parseInt("sepuluh");
4. int[] data = {1, 2}; System.out.println(data[5]);

### Jawaban:  
- int hasil = 15 / 0; = ArithmeticException (pembagian bilangan bulat dengan nol).

- String nama = null; System.out.println(nama.length()); = NullPointerException (memanggil method pada referensi objek bernilai null).

- int nilai = Integer.parseInt("sepuluh"); = NumberFormatException (string "sepuluh" tidak dapat diurai menjadi integer).

- int[] data = {1, 2}; System.out.println(data[5]); = ArrayIndexOutOfBoundsException (mengakses indeks 5 di luar batas indeks 0..1).

## Soal 3 — Cari dan Perbaiki Bug (Debugging)
Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

``` java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```
### Jawaban:
#### 1. Identifikasi Kesalahan pada Kode
Terdapat 2 kesalahan pada kode tersebut:
- Kesalahan 1: Urutan catch tidak tepat
catch (Exception e) ditulis sebelum catch (InputMismatchException e).
Hal ini menyebabkan error karena Exception merupakan induk dari InputMismatchException, sehingga catch yang kedua tidak dapat dijalankan.
- Kesalahan 2: Scanner tidak membersihkan input yang salah
Ketika pengguna memasukkan huruf atau input selain angka, nextInt() akan menghasilkan InputMismatchException.
Input yang salah masih tersimpan di Scanner sehingga program akan terus mengalami error jika dicoba kembali.
Solusinya adalah menggunakan sc.nextLine() untuk membersihkan input yang salah.
#### 2. Kode Setelah Diperbaiki
``` java 
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur Anda: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus memasukkan angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi kesalahan!");
            }
        }

        sc.close();
    }
}
```
```
Masukkan umur: dua
Harus memasukkan angka!
Masukkan umur: 2
Umur Anda: 2
```
#### Penjelasan Perbaikan
- InputMismatchException: Digunakan untuk menangani kesalahan ketika pengguna memasukkan input yang bukan angka.
- sc.nextLine(): Digunakan untuk membersihkan input yang salah agar pengguna bisa mencoba memasukkan angka kembali.
- catch (Exception e): Digunakan untuk menangani kesalahan lainnya.
- break: Digunakan untuk menghentikan perulangan ketika pengguna berhasil memasukkan umur berupa angka.

## Soal 4 — Penggunaan throw dan throws
Buatlah sebuah method public static void tarikSaldo(int saldo, int jumlah) throws Exception dengan ketentuan:

- Jika jumlah <= 0, lempar exception dengan pesan "Jumlah penarikan harus lebih dari 0".
- Jika jumlah > saldo, lempar exception dengan pesan "Saldo tidak mencukupi".
- Jika valid, tampilkan "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah).
Kemudian panggil method tersebut dari main() di dalam blok try-catch (uji dengan kasus gagal, misalnya tarikSaldo(50000, 100000)) dan tampilkan pesan error menggunakan e.getMessage().

### Jawaban:
#### 1. Kode Program
``` java
package Pertemuan_11;
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        System.out.println("Saldo awal: Rp" + saldo);
        System.out.println("Jumlah penarikan: Rp" + jumlah);

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");

        } else if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");

        } else {
            System.out.println("Penarikan berhasil.");
            System.out.println("Sisa saldo: Rp" + (saldo - jumlah));
        }
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
} 
```
```
Saldo awal: Rp50000
Jumlah penarikan: Rp100000
Error: Saldo tidak mencukupi
```
#### Penjelasan:
Program ini menampilkan saldo awal dan jumlah penarikan yang ingin diambil oleh pengguna. Perintah `throw` digunakan untuk melempar exception jika jumlah penarikan tidak valid atau saldo tidak mencukupi, sedangkan `throws` menandakan bahwa metode `tarikSaldo()` dapat menghasilkan exception. Selanjutnya, `try-catch` digunakan untuk menangani kesalahan yang terjadi dan menampilkan pesan error menggunakan `e.getMessage()`. Jika penarikan berhasil, program akan menampilkan sisa saldo setelah dikurangi jumlah penarikan.

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)
Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b. Ketentuan:

1. Tangani jika user memasukkan bukan angka (InputMismatchException).
2. Tangani jika b bernilai 0 (ArithmeticException).
3. Gunakan while (true) agar user diminta mengulang input sampai pembagian berhasil.
4. Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan.
### Jawaban:
#### 1.Kode Program
``` java
package Pertemuan_11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = input.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = input.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                input.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Error: Bilangan tidak boleh dibagi dengan 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        input.close();
    }
} 
```
```
Masukkan bilangan a: abc
Error: Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Error: Bilangan tidak boleh dibagi dengan 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 5
Hasil pembagian: 2
--- Proses pengecekan selesai ---
````
#### Penjelasan:
Program ini menggunakan `while (true)` agar program terus mengulang sampai pembagian berhasil. `try` digunakan untuk menjalankan proses input dan pembagian bilangan, sedangkan `InputMismatchException` menangani kesalahan jika pengguna memasukkan input selain bilangan bulat dan `ArithmeticException` menangani kesalahan jika bilangan dibagi dengan nol. `finally` digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai pada setiap percobaan, sementara `break` digunakan untuk menghentikan perulangan ketika pembagian berhasil.