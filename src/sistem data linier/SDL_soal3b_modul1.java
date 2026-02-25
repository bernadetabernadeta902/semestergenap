public class SDL_soal3b_modul1 {
    public static int fibonacci(int n){
        if ((n == 1) || (n == 0)){ //base case
            return n; //mengembalikan n
        }
        else{ //making progress
            return fibonacci(n - 2) + fibonacci(n - 1);
            /* akan dijalankan terus jika n tidak memenuhi syarat base case
            dan baru akan berhenti jika n memenuhi salah satu syarat base case */
        }
    }
    public static void main(String[] args) {
        int fiboo = fibonacci(6);
        //deklarasi memori bernama fiboo dan inisiasi dengan fibonacci(n=6)
        System.out.println(fiboo);
        //Mencetak dilayar computer isi data dari memori bernama fiboo
    }
}
