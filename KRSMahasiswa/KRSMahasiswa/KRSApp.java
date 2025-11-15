package KRSMahasiswa;

import java.util.Scanner;
public class KRSApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM  : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama : ");
        String nama = input.nextLine();

        mahasiswa mhs = new mahasiswa(nim, nama);

        while (true) {
            System.out.print("\nKode MK      : ");
            String kode = input.nextLine();

            System.out.print("Nama MK      : ");
            String namaMK = input.nextLine();

            System.out.print("SKS          : ");
            int sks = input.nextInt();
            input.nextLine();

            mhs.tambahMK(new matakuliah(kode, namaMK, sks));

            System.out.print("Tambah mata kuliah lagi? (y/n): ");
            String pilih = input.nextLine();

            if (!pilih.equalsIgnoreCase("y")) break;
        }

        mhs.cetakKRS();
    }
}
