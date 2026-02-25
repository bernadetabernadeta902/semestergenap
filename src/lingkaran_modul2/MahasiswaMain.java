package lingkaran_modul2;

import java.util.Scanner;

public class MahasiswaMain {
    public static void main(String[] args) {
        Scanner kei = new Scanner(System.in);
        //membuat objek scanner bernama kei agar user bisa memasukkan input dari keyboard

        System.out.print("Masukkan banyak mahasiswa : ");
        int banyak = kei.nextInt(); //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi
        kei.nextLine(); //

        for (int i = 0; i < banyak; i++) {
            mahasiswa maha = new mahasiswa(); //membuat objek untuk mahasiswa dengan nama maha

            System.out.print("Masukkan nama : ");
            //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            maha.nama = kei.nextLine(); //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi

            System.out.print("Masukkan nilai ujian tengah semester 1 : ");
            //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            maha.uts1 = kei.nextDouble(); //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi

            System.out.print("Masukkan nilai ujian tengah semester 2 : ");
            //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            maha.uts2 = kei.nextDouble(); //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi

            System.out.print("Masukkan nilai ujian akhir semester : ");
            //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            maha.uas = kei.nextDouble(); //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi

            kei.nextLine();
            System.out.println("Nilai total mahasiswa : " +maha.total());
            /*Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            dan data dari memori bernama total*/
            maha.nilai(); //memanggil method nilai dari class maha
            System.out.println();
        }
    }
}
