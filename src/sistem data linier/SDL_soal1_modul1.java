public class SDL_soal1_modul1 {
    public static int paijo(int x) {
        if (x == 0) //base case
            return 0; //mengembalikan 0
        return 2 * paijo(x - 1) + x * x; //making progress
    }

    public static void main(String[] args) {
        int hasil = paijo(4);
        //deklarasi memori bernama hasil dan inisiasi dengan paijo(x=4)
        System.out.println("hasil : " + hasil);
        //Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik dan data dari memori bernama hasil
    }
}