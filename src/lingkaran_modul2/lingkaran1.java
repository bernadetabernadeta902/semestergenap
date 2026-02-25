package lingkaran_modul2;

public class lingkaran1 {
        double r; //deklarasi memori bernama r
        double luas; //deklarasi memori bernama luas
        final double PHI = 3.14; /*deklarasi memori bernama phi dan
        inisiasi dengan 3.14 sebagai nilai tetap*/

        public void luas(){
            r = 7 ; //inisiasi r dengan 7
            luas = PHI * r * r;
            //melakukan perhitungan lalu menyimpan hasil perhitungan ke memori bernama luas

            System.out.println("Luas lingkaran dengan jari=" +r+ " adalah : " +luas);
            /*Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            dan data dari memori bernama r dan luas*/
        }
}
