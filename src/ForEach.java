public class ForEach {

  public static void main(String[] args) {

    String[] nama = { "Muhammad", "Fajrin", "Saputra" };

    for (int i = 0; i < nama.length; i++) {

      System.out.println(nama[i]);

    }

    System.out.println("ini hasil dari for Each");
    for (String data : nama) {

      System.out.println(data);
    }
  }
}
