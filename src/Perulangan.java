public class Perulangan {

  public static void main(String[] args) {

    for (int i = 1; i <= 10; i++) {

      System.out.println("Assalamualaikum, ini for Loop" + i);
    }

    int n = 1;
    while (n <= 10)

    {
      System.out.println("Assalamualaikum,ini while Loop" + n);
      n++;
    }

    int x = 1;
    do {

      if (x == 10) {

        System.out.println("pas");

      }
      System.out.println("Assalamualaikum,ini do while Loop" + x);
      x++;
    } while (x <= 10);
  }

}
