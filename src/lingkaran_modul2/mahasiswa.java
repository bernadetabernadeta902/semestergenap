package lingkaran_modul2;

public class mahasiswa {
    String nama = null; //deklarasi memori bernama nama
    double uts1, uts2, uas, total; //deklarasi memori bernama uts1, uts2, uas, total

    public double total() {
        total = (0.3 * uts1) + (0.3 * uts2) + (0.4 * uas); //lakukan perhitungan dan simpan hasil perhitungan ke memori total
        return total;
    }

    public void nilai() {
        if (total >= 80) {
            System.out.println("Nilai Final: A");
            // melakukan perulangan dengan syarat, jika memenuhi maka akan mencetak "" pada output
        } else if (total >= 65 && total < 80) {
            System.out.println("Nilai Final: B");
            /* melakukan perulangan dengan syarat jika kondisi 1 tidak terpenuhi,
            lalu jika memenuhi maka akan mencetak "" pada output */
        } else if (total >= 55 && total < 65) {
            System.out.println("Nilai Final: C");
            /* melakukan perulangan dengan syarat jika kondisi 1,2 tidak terpenuhi,
            lalu jika memenuhi maka akan mencetak "" pada output */
        } else if (total >= 45 && total < 55) {
            System.out.println("Nilai Final: D");
            /* melakukan perulangan dengan syarat jika kondisi 1,2,3 tidak terpenuhi,
            lalu jika memenuhi maka akan mencetak "" pada output */
        } else {
            System.out.println("Nilai Final: E");
            /* melakukan perulangan dengan syarat,
            jika semua syarat tidak memenuhi maka akan mencetak "" pada output */
        }
    }
}
