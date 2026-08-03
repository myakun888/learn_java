public class Array {

  public static void main(String[] args) {

    /*
     * membuat array itu ada 2 cara
     * cara 1
     * - deklarasi
     * - lalu buat instance objec nya
     */
    // ini deklarasi ny
    int[] dataArray;
    // ini kita buat instance nya
    // tipe data nya int dan panjang ny 10
    dataArray = new int[10];
    // pada array panjang ny tidak bisa bertambah / berkurang alias sudah fix,
    // beda dengan bahasa seperti javascript, php yang di namis
    // jika memerlukan array yang bisa berbah panjang nya pada java, kita bisa
    // menggunakan tipe data colection pada java (akan di bahas di materi lain)
    // dan untuk mengakses nya menggunakan index (urutan array), dan index nya base
    // 0, artinya paling awal itu adalah 0;
    // jadi kalau array kita panjang nya 10;
    // index nya / urutan nyaa di mulai dari 0 , jadi 0-1-2-3-4-5-6-7-8-9
    // mengsi nilai nya
    dataArray[0] = 1;
    // kita mengisi array pada dindex 0 dengan nilai 1
    dataArray[1] = 99;
    dataArray[2] = 25;
    dataArray[3] = 30;
    dataArray[4] = 40;
    dataArray[5] = 50;
    dataArray[6] = 60;
    dataArray[7] = 70;
    dataArray[8] = 80;
    dataArray[9] = 90;

    // mengakses array

    // jika kita ingin mengakses array pada index 9;
    int nilai = dataArray[9];
    System.out.println(nilai);
    // atau bisa langsung

    System.out.println(dataArray[9]);

    // jadi kita sudah tau ya cara menyisipkan nilai / memberi nilai pada arrya
    //
    //
    // cara 2. dengan array literal

    String[] dataNama = new String[] { "muhammad", "fajrin", "saputra" };

    System.out.println(dataNama[0]);// muhammad
    // dengan cara arry literl itu dekalri dan instace nya bisa langsung satu baris
    // bahkan kita bisa lebih singkat dan simpel lagi, kita tidak perlu menulis
    // instance nya

    String[] dataNamaLengkap = { "muhammad fajrin saputra", "cristiano ronaldo", "lenonel messi" };
    System.out.println(dataNamaLengkap[0]);

    // kita juga bisa menggukanakan kata kunci var, (kita sudha bahas di materi
    // variabel)
    var club = new String[] { "Manchester United", "Real Madrid", "Baracelona" };

    // silahkan gunakan yang mana yang lebih nyaman, kalau rekomendasi lebih baik
    // gunakan yang literal simpel

  }

}
