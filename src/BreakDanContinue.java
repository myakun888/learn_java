public class BreakDanContinue {

  public static void main(String[] args) {

    for (int i = 0; i <= 10; i++) {

      System.out.println("Bismillah" + i);
      if (i == 8) {
        break;
        // continue;
      }
    }

    for (int i = 0; i <= 10; i++) {

      if (i % 2 == 0) {
        continue;
      }

      System.out.println("cetak angka" + i);
    }
  }
}
