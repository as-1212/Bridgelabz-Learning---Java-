class Outer {
    private String message = "Hello from Outer class!";

    class Inner {
        void display() {
            System.out.println("Message: " + message);
        }
    }
}

public class OuterInnerDemo {
    public static void main(String[] args) {
        Outer outerObj = new Outer();
        Outer.Inner innerObj = outerObj.new Inner();
        innerObj.display();
    }
}
