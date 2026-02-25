public class SDL_soal2_modul1 {
    public static int upAndDown(int n) {
        System.out.print("\nLevel: " + n);
        if (n < 4) //base case
            upAndDown(n + 1); //making progress

        System.out.print("\nLEVEL: " + n);
        /*Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        dan data dari memori bernama tingkat*/
        return n; //mengembalikan n
    }

    public static void main(String[] args) {
        int tingkat = upAndDown(0);
        //deklarasi memori bernama tingkat dan inisiasi dengan upAndDown(x=0)
        System.out.println();
        System.out.println("Tingkatan : " +tingkat);
        /*Mencetak dilayar computer isi dari tulisan (pesan) yang terletak di antara tanda petik
        dan data dari memori bernama tingkat*/
    }
}
