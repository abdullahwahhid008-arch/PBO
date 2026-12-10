package pertemuan_10.kuis.polymorphism_hewan;

import java.util.Scanner;
import pertahanan.Berkamuflase;
import pertahanan.Berlari_Cepat;
import pertahanan.Hewan;
import pertahanan.Mengeluarkan_Bau;
import pertahanan.Menggunakan_Racun;
import pertahanan.Menyemprotkan_Tinta;

public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      Hewan[] var2 = new Hewan[5];
      System.out.println("==========================================");
      System.out.println("       SISTEM KEMAMPUAN KHUSUS HEWAN");
      System.out.println("==========================================");

      for(int var3 = 0; var3 < var2.length; ++var3) {
         System.out.println("\nData Hewan Ke-" + (var3 + 1));
         System.out.println("------------------------------------------");
         System.out.println("Pilih Kemampuan Hewan:");
         System.out.println("1. Menggunakan Racun");
         System.out.println("2. Menyemprotkan Tinta");
         System.out.println("3. Berkamuflase");
         System.out.println("4. Mengeluarkan Bau");
         System.out.println("5. Berlari Cepat");
         System.out.print("Pilihan: ");
         int var4 = var1.nextInt();
         var1.nextLine();
         if (var4 >= 1 && var4 <= 5) {
            System.out.print("Nama Hewan       : ");
            String var5 = var1.nextLine();
            System.out.print("Umur Hewan       : ");
            int var6 = var1.nextInt();
            var1.nextLine();
            System.out.print("Jenis Kelamin    : ");
            String var7 = var1.nextLine();
            System.out.print("Habitat          : ");
            String var8 = var1.nextLine();
            switch (var4) {
               case 1 -> var2[var3] = new Menggunakan_Racun(var5, var6, var7, var8);
               case 2 -> var2[var3] = new Menyemprotkan_Tinta(var5, var6, var7, var8);
               case 3 -> var2[var3] = new Berkamuflase(var5, var6, var7, var8);
               case 4 -> var2[var3] = new Mengeluarkan_Bau(var5, var6, var7, var8);
               case 5 -> var2[var3] = new Berlari_Cepat(var5, var6, var7, var8);
            }

            System.out.println("Data hewan berhasil disimpan!");
         } else {
            System.out.println("Pilihan tidak valid!");
            --var3;
         }
      }

      System.out.println("\n==========================================");
      System.out.println("           HASIL DATA HEWAN");
      System.out.println("==========================================");

      for(int var9 = 0; var9 < var2.length; ++var9) {
         System.out.println("\nData Hewan Ke-" + (var9 + 1));
         System.out.println("------------------------------------------");
         var2[var9].tampilkanData();
         var2[var9].bertahan();
      }

      System.out.println("\n==========================================");
      System.out.println("             PROGRAM SELESAI");
      System.out.println("==========================================");
      var1.close();
   }
}
