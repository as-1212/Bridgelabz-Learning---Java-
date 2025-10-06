import java.util.Scanner;
public class Calculator {
    static boolean isValid(String exp) {
        int bal = 0;
        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (!(Character.isDigit(c) || "+-*/() ".indexOf(c) >= 0)) {
return false;
}
            if (c == '(') {
bal++;
}
            if (c == ')') {
bal--;
}
            if (bal < 0) {
return false;
}
        }
        return bal == 0;
    }
    static int evalSimple(String exp) {
        ArrayList<Integer> nums = new ArrayList<>();
        ArrayList<Character> ops = new ArrayList<>();
        for (int i = 0; i < exp.length();) {
            if (exp.charAt(i) == ' ') { 
i++; 
continue; 
}
            if (Character.isDigit(exp.charAt(i))) {
                int j = i;
                while (j < exp.length() && Character.isDigit(exp.charAt(j))) {
 		 j++;
	     }
                nums.add(Integer.parseInt(exp.substring(i, j)));
                i = j;
            } 
else {
                ops.add(exp.charAt(i));
                i++;
            }
        }
        for (int i = 0; i < ops.size();) {
            char op = ops.get(i);
            if (op == '*' || op == '/') {
                int a = nums.get(i), b = nums.get(i+1);
                nums.set(i, op=='*'? a*b : a/b);
                nums.remove(i+1);
                ops.remove(i);
            } 
else {
i++;
}
        }
        int res = nums.get(0);
        for (int i = 0; i < ops.size(); i++) {
            res = ops.get(i)=='+'? res+nums.get(i+1):res-nums.get(i+1);
        }
        return res;
    }
    static int eval(String exp) {
        while (exp.contains("(")) {
            int l = exp.lastIndexOf("(");
            int r = exp.indexOf(")", l);
            int val = evalSimple(exp.substring(l+1,r));
            exp = exp.substring(0,l)+val+exp.substring(r+1);
        }
        return evalSimple(exp);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exp = sc.nextLine();
        if (!isValid(exp)) {
            System.out.println("Invalid Expression");
            return;
        }
        System.out.println("Result: " + eval(exp));
    }
}
