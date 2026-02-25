package lingkaran_modul2;

import java.util.Scanner;

public class BujurSangkarMain {
    public static void main (String[] args) {
        bujurSangkar bujur1 = new bujurSangkar();
        //membuat objek untuk bujurSangkar dengan nama bujur1
        bujurSangkar bujur2 = new bujurSangkar();
        //membuat objek untuk bujurSangkar dengan nama bujur2

        Scanner tombol = new Scanner(System.in);
        //membuat objek scanner bernama tombol agar user bisa memasukkan input dari keyboard

        System.out.print("Masukkan sisi bujur sangkar I : ");
        //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        bujur1.sisi = tombol.nextInt();
        //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi

        System.out.print("Masukkan sisi bujur sangkar II: ");
        //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        bujur1.sisi = tombol.nextInt();
        //membaca dan menyimpan nilai input dari keyboard ke memori bujur1.sisi

        System.out.println("Luas Bujur Sangkar dengan sisi  =" + bujur1.sisi + " adalah " + bujur1.luas());
        /*Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        dan data dari memori bernama bujur1 sisi dan luas*/

        System.out.println("Luas Bujur Sangkar dengan sisi  =" + bujur2.sisi + " adalah " + bujur2.luas());
        /*Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        dan data dari memori bernama bujur2 sisi dan luas*/
    }
}
