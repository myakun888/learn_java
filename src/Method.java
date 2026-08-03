/**
 * Method
 */
public class Method {

  static Integer nilai;

  public static void main(String[] args) {

    System.out.println(nilai);
    salam();
    salam("Muhammad Fajrin", "Selamat Pagi");

    nama2("muhammad", "fajrin", "saputra");

    System.out.println(rec(10));
    System.out.println("recuirsive");
    System.out.println(10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1);
  }

  static void salam() {

    System.out.println("Assalamualaikum");
  }

  static void salam(String nama, String waktu) {

    System.out.println("Assalamualaikum " + nama + " " + waktu);
  }

  static void nama2(String... nama) {

    System.out.println("ini tipe variabel argument");
    for (String x : nama) {
      System.out.println("Assalamualaikum " + x);
    }

  }

  static int rec(int n) {

    if (n == 0 || n == 1) {
      return 1;
    } else {

      return n * rec(n - 1);
    }
  }

}
