public class If {

  public static void main(String[] args) {

    int usia = 16;

    if (usia >= 17) {

      System.out.println("anda berhak mendapatkan KTP");
    } else {

      System.out.println("anda masih di bawah umur");
    }

    int nilai = 7;

    if (nilai >= 8) {

      System.out.println("Nilai Anda A");
    } else if (nilai >= 6) {

      System.out.println("Nilai Anda B");
    } else if (nilai >= 4) {

      System.out.println("Nilai Anda C");
    } else {

      System.out.println("Nilai Anda D");
    }
  }
}
