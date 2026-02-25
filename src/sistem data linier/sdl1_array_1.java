import java.util.Scanner;
public class sdl1_array_1 {
    static final int ELEMENTS = 8;

    public static void main(String[] args) throws Exception {
        Scanner cin = new Scanner(System.in);
        int i;
        double[] a = new double[ELEMENTS];
        for (i = 0; i <= ELEMENTS - 1; i++) {
            //kalo -1 dihilangkan maka output akan melebihi indeks array
            System.out.print("Enter a value for element " + i + ": ");
            a[i] = Double.parseDouble(cin.nextLine());
        }

        for (i = 0; i <= ELEMENTS - 1; i++) {
            //kalo i++ maka semua akan di print, kalo i+=2 maka yang di print yang indeks 0,2,4,6,8
            //if (i % 2 != 0) { //ngga dipake
                System.out.print(a[i] + " ");
           // }
        }
    }
}