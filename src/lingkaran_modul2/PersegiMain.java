package lingkaran_modul2;

import javax.swing.*;

public class PersegiMain {
    public static void main (String[] args) {
        persegi objPersegi=new persegi(); //membuat objek untuk persegi dengan nama objPersegi

        objPersegi.panj=Integer.parseInt(JOptionPane.showInputDialog("Masukkan Panjang"));
        /*memanggil method panj dan memasukkan "" lalu pada tipe data int
        dan akan menampilkan error jika data yang diinput salah*/
        objPersegi.lebar=Integer.parseInt(JOptionPane.showInputDialog("Masukkan Lebar"));
        /*memanggil method lebar dan memasukkan "" lalu pada tipe data int
        dan akan menampilkan error jika data yang diinput salah */
        JOptionPane.showMessageDialog(null, "Luas dari persegi dengan panjang="+objPersegi.panj
                +" dan lebar = " +objPersegi.lebar+ " adalah "+objPersegi.luas());
        //menampilkan interface berupa pesan didalam tanda kutip
    }
}
