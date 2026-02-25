public class Soal1 {
    public static String kategorize (int datapasien){ //deklarasi method main
        if (datapasien >= 0 && datapasien <=10){
            return "hijau";
            /*mengecek jika datapasien lebih dari sama dengan 0 dan kurang dari sama dengan 10
            maka akan mengembalikan/memasukkan hijau ke kategori*/
        }
        else if (datapasien >= 11 && datapasien <= 50){
            return "oranye";
            /*mengecek jika datapasien lebih dari sama dengan 11 dan kurang dari sama dengan 50
            maka akan mengembalikan/memasukkan oranye ke kategori*/
        }
        else{
            return "merah";
            /*mengecek jika datapasien tidak memenuhi kondisi 1 & 2
            maka akan mengembalikan/memasukkan merah ke kategori*/
        }
    } //akhir blok kategorize

    public static void main(String[] args) {
        int[] jumlahpasien = {4, 48, 35, 86, 9, 23, 59, 8, 40, 100}; //deklarasi data ke dalam memori array bernama jumlahpasien
        int hijau=0, oranye=0, merah=0, total = 0; //deklarasi 0 ke dalam memori bernama hijau, oranye, merah, total
        int max = jumlahpasien[0], min = jumlahpasien[0]; //deklarasi data dari memori bernama jumlahpasien ke dalam memori bernama max & min
        double ratarata = 0; //deklarasi 0 ke dalam memori bernama ratarata

        System.out.println("Daerah \t Jumlah Pasien \t Kategori"); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        System.out.println("============================="); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik

        for (int i = 0; i < jumlahpasien.length; i++){ //Melakukan perulangan dengan syarat selama i kurang dari panjang data jumlahpasien
            int datapasien = jumlahpasien[i]; //menginisiasi data dari memori jumlahpasien ke memori brnama datapasien
            String kategori = kategorize(datapasien); //menginisiasi data dari memori kategorize ke memori bernama kategori
            total = total + datapasien; //menyimpan hasil hitungan ke memori bernama total
            ratarata=(double)total / 10; //menyimpan hasil hitungan ke memori bernama ratarata

            if (datapasien > max){
                max = datapasien;
                /*mengecek jika datapasien lebih besar dari max
                maka datapasien akan dimasukkan ke memori bernama max*/
            }
            else if (datapasien < min){
                min = datapasien;
                /*mengecek jika datapasien lebih bkecil dari min
                maka datapasien akan dimasukkan ke memori bernama min*/
            }

            if(kategori.equals("Hijau")){
                hijau++;
                /*mengecek jika kategori hijau
                maka hijau akan di increment*/
            }
            else if (kategori.equals("Oranye")){
                oranye++;
                /*mengecek jika kategori oranye
                maka oranye akan di increment*/
            }
            else{
                merah++;
                /*mengecek jika tidak memenuhi kedua kondisi
                maka merah yang akan di increment*/
            }

            System.out.printf("%-12d%-15d%s\n",(i+1), datapasien, kategori); //untuk merapikan/mengformat datapasien dan kategori
        } //akhir blok for
        System.out.println("============================="); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        System.out.println("jumlah total pasien           = " + total); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama total
        System.out.println("Rata-rata jumlah pasien       = " + ratarata); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama ratarata
        System.out.println("Jumlah pasien terbanyak       = " + max); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama max
        System.out.println("Jumlah pasien paling sedikit  = " + min); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama min
        System.out.println("Jumlah daerah zona hijau      = " + hijau); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama hijau
        System.out.println("Jumlah daerah zona merah      = " + merah); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama merah
        System.out.println("Jumlah daerah zona oranye     = " + oranye); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama oranye
    } //akhir blok main
} //akhir blok class



