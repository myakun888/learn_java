public class Testing {

  // nilai default value hanya di berikan di level class, bukan di variabel lokal
  // di dalam metodh main
  static int integer;
  static boolean iniBool;
  static byte defByte;
  static short defShort;
  static int defInt;
  static long defLong;
  static float defFloat;
  static double defDouble;
  static char defChar;
  static boolean defBoolean;

  public static void main(String[] args) {
    System.out.println(integer); // 0
    System.out.println(iniBool); // false

    /// -----------------
    // public int data; // kalau di dkelarsi di main / local variabel ini java tidak
    /// memberikan default
    // value
    // System.out.println(data); // ini error
    //
    //
    //
    //
    long nilai = 90000000000000L;
    System.out.println(nilai);

    integer = 30;

    Integer intBukanPrimitf = integer;

    int x = 30;
    Integer ubah = x;

    int xLagi = ubah;

    short ubahlag = ubah.shortValue();

    int xl = intBukanPrimitf.intValue();

    Integer nx = null;

    Integer xx = 10;
    System.out.println(nx);

    int ubahNx = nx.intValue();

    Integer zz = 10;

    String data = "data";

    // float yy = (float) zz;

    float yy = zz.floatValue();

    Float Float = zz.floatValue();

    long xyz = 100L;
    int yyy = (int) xyz;

    Long zzz = 100L;
    int yyyy = zzz.intValue();
  }

}
