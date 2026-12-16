# Pertemuan 11 — Exception Handling

Catatan praktikum dan penyelesaian latihan **Exception Handling** pada pemrograman Java, mencakup analisis eksekusi `try-catch-finally`, identifikasi jenis *exception*, *debugging*, penggunaan `throw` dan `throws`, serta kombinasi *multi-catch*, perulangan, dan `finally`[cite: 1, 2, 3].

## Ringkasan Materi & Soal

| Bagian | Topik Utama | Keluaran |
| :--- | :--- | :--- |
| **Soal 1** | Alur `try`, `catch`, `finally`, dan `ArrayIndexOutOfBoundsException` | Analisis output & penjelasan baris `"B"` |
| **Soal 2** | Jenis runtime & parse exception pada Java | Daftar kelas `Exception` + alasan |
| **Soal 3** | Perbaikan bug urutan `catch` dan buffer `Scanner` | `Soal3.java` |
| **Soal 4** | Validasi penarikan saldo dengan `throw` dan `throws` | `Soal4.java` |
| **Soal 5** | Pembagian bilangan bulat (`while`, *multi-catch*, `finally`) | `Soal5.java`[cite: 3] |

## 1. Tebak Output (`try`, `catch`, `finally`)

Potongan kode yang diuji:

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