public class Switch {

  public static void main(String[] args) {

    String nilai = "A";

    String xx = switch (nilai) {
      case "A" -> "nilai Anda Baik";
      case "B", "C" -> "nilai Anda Baik";
      default -> "nilai Anda Baik";

    };

    System.out.println(nx);

  }

}
