import java.util.Scanner;
public class Soal2 {
        static Scanner modus = new Scanner(System.in); //membuat objek scanner bernama modus agar user bisa memasukkan input dari keyboard
        public static String kategorize(int datapasien) {
            if (datapasien >= 0 && datapasien <= 10) {
                return "hijau";
                /*mengecek jika datapasien lebih dari sama dengan 0 dan kurang dari sama dengan 10
                maka akan mengembalikan/memasukkan hijau ke kategori*/
            }
            else if (datapasien >= 11 && datapasien <= 50) {
                return "oranye";
                /*mengecek jika datapasien lebih dari sama dengan 11 dan kurang dari sama dengan 50
                maka akan mengembalikan/memasukkan oranye ke kategori*/
            } else {
                return "merah";
                /*mengecek jika datapasien tidak memenuhi kondisi 1 & 2
                maka akan mengembalikan/memasukkan merah ke kategori*/
            }
        }

        public static void main(String[] args) {
            System.out.print("Masukkan banyak daerah : "); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            int N = modus.nextInt(); //membaca dan menyimpan nilai input dari keyboard ke memori bernama N

            int[] jumlahpasien = new int[N]; //Menginisiasi array jumlahpasien sebanyak data dari memori N
            int hijau = 0, oranye = 0, merah = 0, max = 0, min = 0, total = 0;
            //deklarasi 0 ke dalam memori bernama hijau, oranye, merah, max, min, total

            for (int i = 0; i < N; i++) { //Melakukan perulangan dengan syarat selama i kurang dari data memori N
                System.out.print("Masukkan jumlah pasien daerah ke-" + (i + 1) + " : "); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan isi data dari memori i
                jumlahpasien[i] = modus.nextInt(); //membaca dan menyimpan nilai input dari keyboard ke memori bernama jumlahpasien

                if (i == 0) {
                    max = jumlahpasien[i];
                    min = jumlahpasien[i];
                    /*mengecek jika i == 0
                    maka jumlahpasien akan dimasukkan ke memori bernama max dan min*/
                }
                total = total + jumlahpasien[i]; //menyimpan hasil hitungan ke memori bernama total

                if (jumlahpasien[i] > max) {
                    max = jumlahpasien[i];
                     /*mengecek jika data dari jumlahpasien lebih besar dari max
                    maka jumlahpasien akan dimasukkan ke memori bernama max*/
                }

                if (jumlahpasien[i] < min) {
                    min = jumlahpasien[i];
                     /*mengecek jika jumlahpasien kurang dari min
                    maka jumlahpasien akan dimasukkan ke memori bernama min*/
                }

                String kategori = kategorize(jumlahpasien[i]); //menginisiasi data dari memori kategorize ke memori bernama kategori

                if (kategori.equals("Hijau")) {
                    hijau++;
                    /*mengecek jika kategori hijau
                maka hijau akan di increment*/
                }
                else if (kategori.equals("Oranye")) {
                    oranye++;
                    /*mengecek jika kategori oranye
                maka oranye akan di increment*/
                }
                else {
                    merah++;
                     /*mengecek jika tidak memenuhi kedua kondisi
                    maka merah yang akan di increment*/
                }
            }
            double ratarata = (double) total / N; //menyimpan hasil hitungan ke memori bernama ratarata
            System.out.println("\n================================"); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            System.out.println("no\tJumlah pasien\tkategori"); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            System.out.println("================================"); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik

            for (int i = 0; i < N; i++) { //Melakukan perulangan dengan syarat selama i kurang dari N
                System.out.println((i + 1) + "\t" + jumlahpasien[i] + "\t\t" + kategorize(jumlahpasien[i]));
                //Mencetak dilayar computer isi dari memori i , isi dari memori jumlahpasien dan isi dari memori kategorize
            }
            System.out.println("============================="); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
            System.out.println("Total pasien                  = " + total); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama total
            System.out.println("Rata-rata jumlah pasien       = " + ratarata); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama ratarata
            System.out.println("Jumlah pasien terbanyak       = " + max); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama max
            System.out.println("Jumlah pasien paling sedikit  = " + min); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama min
            System.out.println("Jumlah daerah zona hijau      = " + hijau); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama hijau
            System.out.println("Jumlah daerah zona oranye     = " + oranye); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama oranye
            System.out.println("Jumlah daerah zona merah      = " + merah); //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama merah
        }
    }
