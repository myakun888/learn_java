package belajar;

public class Operator {

  public static void main(String[] args) {

    // Integer x = 10;
    // Integer y = 5;
    //
    // // boolean status = x > y;
    // System.out.println(x > y);
    // System.out.println(x < y);
    // System.out.println(x >= y);
    // System.out.println(x <= y);
    // System.out.println(x == y);
    // System.out.println(x != y);
    // System.out.println("coba");
    //
    //
    //
    int absen = 80;
    int nilaiAkhir = 90;
    boolean lulusAbsen = absen >= 70; // true
    boolean lulusNilaiAkhir = nilaiAkhir >= 65; // true

    // ini contoh &&
    boolean status = lulusAbsen && lulusNilaiAkhir;
    // kedua nilai harus posisi nya true, maka akan menghasilkan treu
    System.out.println(status); // true
    //
    //
    int absen2 = 10;
    int nilaiAkhir2 = 90;

    boolean lulusAbsen2 = absen2 >= 70; // false
    boolean lulusNilaiAkhir2 = nilaiAkhir2 >= 65; // true
    boolean status2 = lulusAbsen2 || lulusNilaiAkhir2;

    // salah satu jika ada salah satu nilai ada true, maka hasil akan true
    System.out.println(status2); // true
    //
    //

    boolean benar = true;
    boolean kebalikan = !benar; // false
    System.out.println(kebalikan); // false
    System.out.println(!kebalikan); // true
  }
}
