import java.util.Arrays;

public class Stringg {

  public static void main(String[] args) {

    String namaDepan, namaBelakang, namaLengkap;

    namaDepan = " Muhammad Fajrin ";
    namaBelakang = " Saputra ";
    namaLengkap = namaDepan + " " + namaBelakang;

    System.out.println(namaDepan);
    System.out.println(namaBelakang);
    System.out.println(namaLengkap);

    final String YARRABI = "ALLAH";

    System.out.println(YARRABI);

    String dataString = new String("bismillah");

    System.out.println(dataString);

    System.out.println("bismillah \rsukses\nsip");

    String multiLine = """
        ini adalah string literal
        dan anda bisa menulis string
        lebih dari satu bari
        """;
    // System.out.println(multiLine);

    String kalimat1 = """
        Assalamualaikum
        """;

    String kalimat2 = """
          Assalamualaikum
        """;

    String kalimat3 = """
            Assalamualaikum
        """;

    String[] kumpulanKalimat = { kalimat1, kalimat2, kalimat3 };

    for (String kalimat : kumpulanKalimat) {

      System.out.println(kalimat);
    }

    String nilai1 = "satu";
    String rasulAllah = "Muhammad saw";

    System.out.println(nilai1.length());
    System.out.println(rasulAllah.length());

    String[] data = { "muhammad", "fajrin", "saputra" };

    System.out.println(data[0]);

    System.out.println(Arrays.toString(data));

  }
}
