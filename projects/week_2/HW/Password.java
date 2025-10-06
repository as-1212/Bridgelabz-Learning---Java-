import java.util.Scanner;
public class Password {
    public static int[] analyze(String pass) {
        int u=0,l=0,d=0,s=0;
        for (int i=0;i<pass.length();i++) {
            char c=pass.charAt(i);
            if (c>=65 && c<=90) {
                u++;
            }
            else if (c>=97 && c<=122) {
                l++;
            }
            else if (c>=48 && c<=57) {
                d++;
            }
            else {
                s++;
            }
        }
        return new int[]{u,l,d,s};
    }
    public static int score(String pass) {
        int[] c=analyze(pass);
        int sc=0;
        if(pass.length()>8) {
                sc+=(pass.length()-8)*2;
	}
        if(c[0]>0) {
                sc+=10;
        }
        if(c[1]>0) {
                sc+=10;
        }
        if(c[2]>0) {
                sc+=10;
        }
        if(c[3]>0) {
                sc+=10;
        }
        if(pass.contains("123")||pass.contains("abc")||pass.contains("qwerty")) {
                sc-=10;
	}
        return sc;
    }
    public static String strength(int sc) {
        if(sc<=20) {
                return "Weak";
        }
        if(sc<=50) {
                return "Medium";
        }
        return "Strong";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[] passes=new String[3];
        for(int i=0;i<3;i++) {
                passes[i]=sc.nextLine();
        }
        System.out.printf("%-15s %-8s %-8s %-8s%-10s\n","Password","Len","U","L","D","S","Strength");
        for(String p:passes) {
            int[] a=analyze(p);
            int s=score(p);
            System.out.printf("%-15s %-8d %-8d%-10s\n",p,p.length(),a[0],a[1],a[2],a[3],strength(s));
        }
    }
}
