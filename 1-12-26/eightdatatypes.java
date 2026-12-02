
public class eightdatatypes {

    byte a;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean b;
    String str;

    public void print() {

        System.out.println("Byte: " + a);
        System.out.println("Short: " + s);
        System.out.println("Integer: " + i);
        System.out.println("Long: " + l);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Character: " + c);
        System.out.println("Boolean: " + b);
        System.out.println("String: " + str);
    }

    public static void main(String[] args) {

        eightdatatypes obj = new eightdatatypes();

        obj.print();
    }
}
