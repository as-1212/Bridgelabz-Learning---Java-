import java.util.Scanner;
class CalculatorSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number: ");
        double firstNumber = input.nextDouble();
        System.out.println("Enter second number: ");
        double secondNumber = input.nextDouble();
        System.out.println("Enter operator (+, -, *, /): ");
        String operator = input.next();
        double result = 0;
        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } 
				else {
                    System.out.println("error");
                    return;
                }
                break;
            default case:
                System.out.println("Invalid Operator");
                return;
        }
        System.out.println("Result: " + result);
    }
}
