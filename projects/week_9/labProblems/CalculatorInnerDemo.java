interface MathOperation {
    int operate(int a, int b);
}

public class CalculatorInnerDemo {

    // Static Nested Class
    static class Operation {
        static int add(int a, int b) {
            return a + b;
        }
    }

    void performOperations() {
        // Local Inner Class
        class Subtraction {
            int subtract(int a, int b) {
                return a - b;
            }
        }

        Subtraction sub = new Subtraction();
        MathOperation multiply = new MathOperation() {
            public int operate(int a, int b) {
                return a * b;
            }
        };

        System.out.println("Addition: " + Operation.add(10, 5));
        System.out.println("Subtraction: " + sub.subtract(10, 5));
        System.out.println("Multiplication: " + multiply.operate(10, 5));
    }

    public static void main(String[] args) {
        CalculatorInnerDemo obj = new CalculatorInnerDemo();
        obj.performOperations();
    }
}
