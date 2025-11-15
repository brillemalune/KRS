package KRSMahasiswa;

import java.util.ArrayList;
public class mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<matakuliah> krs = new ArrayList<>();
    private int totalSKS = 0;

    public mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public boolean tambahMK(matakuliah mk) {
        if (totalSKS + mk.getSks() > 24) {
            System.out.println("SKS melebihi batas maksimal (24)");
            return false;
        }
        krs.add(mk);
        totalSKS += mk.getSks();
        return true;
    }

    public void cetakKRS() {
        System.out.println("\n================== KARTU RENCANA STUDI ==================\n");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("\n---------------------------------------------------------");

        System.out.println("---------------------------------------------------------");
        System.out.println("| Kode MK  | Nama Mata Kuliah                     | SKS |");
        System.out.println("---------------------------------------------------------");

        for (matakuliah mk : krs) {
            System.out.printf("| %-8s | %-36s | %-3d |\n",
                    mk.getKode(), mk.getNama(), mk.getSks());
        }
        System.out.println("---------------------------------------------------------");
        System.out.println("Total SKS : " + totalSKS);
        System.out.println("---------------------------------------------------------");
        System.out.println();
        System.out.println("                               TTD KPS:");
        System.out.println("                               _______________");
        System.out.println("                               " + nama);
        System.out.println("                               " + nim);
        System.out.println();
    }
}