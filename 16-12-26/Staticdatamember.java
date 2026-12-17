class Staticdatamember {

    int rollNo;
    String name;
    static String college = "HICET";

    Staticdatamember(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " " + name + " " + college);
    }

    public static void main(String[] args) {

        Staticdatamember s1 = new Staticdatamember(101, "Gokul");
        Staticdatamember s2 = new Staticdatamember(102, "Dhinesh");

        s1.display();
        s2.display();
    }
}