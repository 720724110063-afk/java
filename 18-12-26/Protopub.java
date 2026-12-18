class Parent {
    protected void display() {
        System.out.println("Parent class");
    }
}

class Child extends Parent {
    @Override
    public void display() {
        System.out.println("Child class");
    }
}

class Protopub {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}