public class Number {

  public static void main(String[] args) {

    // float iniFloat = 10.12f;
    // double iniDoube = 12.2024;
    //
    // int decimalInt = 25;
    // int hexInt = 0xA328;
    //
    // int binInt = 0b01010101;
    //
    // long total = 100_000_000_000_000L;
    // int total2 = 1_000_000_000;
    //
    // System.out.println(total);
    // System.out.println(total2);

    byte inibyte = 10; // max 128
    short inishort = inibyte; // 32,767 ini range
    int iniInt = inishort;
    long iniLong = iniInt;
    float iniFloat = iniLong;
    double iniDouble = iniFloat;

    float float2 = (float) iniDouble;
    long long2 = (long) float2;
    int int2 = (int) long2;
    short short2 = (short) int2;
    byte byte2 = (byte) short2;

    char data;

    System.out.print(data);

  }
}
