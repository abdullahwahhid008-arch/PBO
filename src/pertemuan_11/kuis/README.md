# Latihan Pertemuan 11 — Exception Handling

## Deskripsi

Catatan praktikum dan penyelesaian **Latihan Pertemuan 11: Exception Handling** dalam bahasa pemrograman Java. Materi mencakup analisis output `try-catch-finally`, identifikasi jenis *exception*, debugging, penggunaan `throw` dan `throws`, serta penanganan beberapa jenis exception dengan perulangan dan blok `finally`.

## Daftar Isi

- [Tujuan Latihan](#tujuan-latihan)
- [Struktur Folder](#struktur-folder)
- [Soal 1 — Tebak Output](#soal-1--tebak-output)
- [Soal 2 — Identifikasi Jenis Exception](#soal-2--identifikasi-jenis-exception)
- [Soal 3 — Debugging](#soal-3--debugging)
- [Soal 4 — Throw dan Throws](#soal-4--throw-dan-throws)
- [Soal 5 — Multiple Catch, Loop, dan Finally](#soal-5--multiple-catch-loop-dan-finally)
- [Penerapan ke Project dan Catatan Kelas](#penerapan-ke-project-dan-catatan-kelas)
- [Cara Menjalankan Program dan Push ke GitHub](#cara-menjalankan-program-dan-push-ke-github)
- [Kesimpulan](#kesimpulan)

## Tujuan Latihan

1. Memahami alur eksekusi blok `try`, `catch`, dan `finally`.
2. Mengidentifikasi jenis `Exception` berdasarkan kondisi operasi kode.
3. Menemukan dan memperbaiki kesalahan pada kode *exception handling* dan `Scanner`.
4. Memahami perbedaan kata kunci `throw` dan `throws`.
5. Menerapkan beberapa blok `catch`, perulangan `while (true)`, dan blok `finally` pada proses input.

## Struktur Folder

```text
src/
└── pertemuan_11/
    └── kuis/
        ├── Soal3.java
        ├── soal4.java
        ├── soal5.java
        └── README.md
```

| File | Fungsi |
| --- | --- |
| `README.md` | Dokumentasi jawaban soal, pembahasan, dan catatan penerapan project |
| `Soal3.java` | Validasi input umur menggunakan `Scanner`, perulangan, dan `try-catch` |
| `soal4.java` | Validasi penarikan saldo menggunakan `throw` dan `throws` |
| `soal5.java` | Pembagian dua bilangan bulat dengan validasi input, loop, dan `finally` |

> **Catatan:** Soal 1 dan Soal 2 berupa soal analisis sehingga tidak memerlukan file `.java` terpisah.

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

### Kode

```java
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

### Output Console

```text
A
C
D
E
```

### Pembahasan

- `"A"` tercetak karena pernyataan pertama di dalam blok `try` berjalan normal.
- Array `angka` memiliki indeks `0`, `1`, dan `2`. Mengakses `angka[3]` memicu `ArrayIndexOutOfBoundsException`.
- Eksekusi berpindah ke blok `catch` dan mencetak `"C"`.
- Blok `finally` dijalankan dan mencetak `"D"`.
- Setelah blok `try-catch-finally` selesai, program mencetak `"E"`.

**Apakah baris `"B"` ikut tercetak?** Tidak. Baris tersebut dilewati karena exception terjadi lebih dahulu saat mengakses `angka[3]`.

## Soal 2 — Identifikasi Jenis Exception

| No. | Kondisi kode | Jenis exception |
| --- | --- | --- |
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` — pembagian bilangan bulat dengan nol |
| 2 | `String nama = null; System.out.println(nama.length());` | `NullPointerException` — memanggil method pada referensi `null` |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` — teks tidak dapat dikonversi menjadi `int` |
| 4 | `int[] data = {1, 2}; System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` — indeks berada di luar batas array |

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Kesalahan pada Kode Awal

1. **Urutan `catch` terbalik:** Jika `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`, blok yang lebih spesifik tidak dapat dicapai karena `InputMismatchException` merupakan turunan dari `Exception`.
2. **Token input tidak dibersihkan:** Jika input bukan angka, token yang salah masih berada di buffer `Scanner`. Pemanggilan `sc.nextLine()` membuang sisa input tersebut agar program dapat meminta input kembali.

### Kode Perbaikan (`Soal3.java`)

```java
package pertemuan_11.kuis;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();
            } catch (java.util.NoSuchElementException e) {
                System.out.println("Tidak ada input.");
                break;
            }
        }

        sc.close();
    }
}
```

## Soal 4 — Penggunaan `throw` dan `throws`

### Kode Program (`soal4.java`)

```java
package pertemuan_11.kuis;

public class soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

| Kata kunci | Fungsi |
| --- | --- |
| `throw` | Melempar objek exception secara langsung ketika kondisi tertentu terpenuhi |
| `throws` | Mendeklarasikan pada method bahwa exception dapat diteruskan ke pemanggil |

### Contoh Output

```text
Saldo tidak mencukupi
```

## Soal 5 — Multiple Catch, Loop, dan Finally

Program menggunakan dua blok `catch` terpisah untuk menangani `InputMismatchException` dan `ArithmeticException`. Ini bukan sintaks *multi-catch* `catch (A | B e)`, melainkan beberapa handler dengan penanganan yang berbeda.

### Kode Program (`soal5.java`)

```java
package pertemuan_11.kuis;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Error: Tidak bisa melakukan pembagian dengan nol (b = 0)!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

## Penerapan ke Project dan Catatan Kelas

- **Polymorphism dan exception handling:** Diterapkan pada project sesuai materi lanjutan setelah latihan lima soal.
- **Pertemuan 13:** Project disiapkan dalam bentuk GUI untuk presentasi.

## Cara Menjalankan Program dan Push ke GitHub

Jalankan perintah berikut dari direktori root project `PBO-GitHub` di PowerShell:

```powershell
New-Item -ItemType Directory -Force bin
javac -d bin src\pertemuan_11\kuis\Soal3.java src\pertemuan_11\kuis\soal4.java src\pertemuan_11\kuis\soal5.java
```

Jalankan program yang diinginkan:

```powershell
java -cp bin pertemuan_11.kuis.Soal3
java -cp bin pertemuan_11.kuis.soal4
java -cp bin pertemuan_11.kuis.soal5
```

Untuk push hanya folder kuis Pertemuan 11 ke GitHub:

```powershell
git add src/pertemuan_11/kuis
git commit -m "Update meeting 11 quiz"
git push origin main
```

## Kesimpulan

Latihan Pertemuan 11 melatih pemahaman penanganan kesalahan pada Java melalui analisis alur `try-catch-finally`, pengenalan tipe exception, perbaikan bug pada blok `catch` dan `Scanner`, penggunaan `throw` serta `throws`, hingga kombinasi perulangan dan blok `finally`.

- **Penyusun:** Abdullah Wahid
- **Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)
- **Pertemuan:** 11 — Exception Handling
- **Bahasa:** Java
