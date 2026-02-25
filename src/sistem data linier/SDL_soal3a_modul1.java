public class SDL_soal3a_modul1 {
    public static int fibo(int n){
        if (n == 2){ //base case akan dijalankan jika n=2
            return 1; //mengembalikan 1
        }
        else if (n == 1){ //base case akan dijalankan jika n=1
            return 1; //mengembalikan 1
        }
        else{ //making progress
            return fibo (n - 2) + fibo (n - 1);
            //akan terus dijalankan jika n tidak memenuhi syarat base case 1 & 2
        }
    }
    public static void main(String[] args) {
        int fiboo = fibo(6);
        //deklarasi memori bernama fiboo dan inisiasi dengan fibo(x=6)
        System.out.println(fiboo);
        //Mencetak dilayar computer isi data dari memori bernama fiboo
    }
}
