import java.util.Scanner;
public class Compressor {
    public static char[] uniqueChars(String text) {
        char[] arr=new char[text.length()];
        int count=0;
        for(int i=0;i<text.length();i++) {
            char c=text.charAt(i);
            boolean found=false;
            for(int j=0;j<count;j++) {
                if(arr[j]==c) {
                    found=true;
                }
                if(!found) {
                arr[count++]=c;
                }
            }
        }
        char[] res=new char[count];
        for(int i=0;i<count;i++) {
            res[i]=arr[i];
        }
        return res;
    }
    public static int[] freq(String text,char[] chars) {
        int[] f=new int[chars.length];
        for(int i=0;i<text.length();i++) {
            char c=text.charAt(i);
            for(int j=0;j<chars.length;j++) {
                if(chars[j]==c) {
                    f[j]++;
                }
            }
        }
        return f;
    }
    public static String[] mapping(char[] chars,int[] f) {
        String[] map=new String[chars.length];
        for(int i=0;i<chars.length;i++) {
            map[i]=Integer.toString(i);
        }
        return map;
    }
    public static String compress(String text,char[] chars,String[] codes) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<text.length();i++) {
            char c=text.charAt(i);
            for(int j=0;j<chars.length;j++) {
                if(chars[j]==c) {
                    sb.append(codes[j]);
                }
            }
        }
        return sb.toString();
    }
    public static String decompress(String comp,char[] chars,String[] codes) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<comp.length();i++) {
            String s=comp.substring(i,i+1);
            for(int j=0;j<codes.length;j++) {
                if(codes[j].equals(s)) {
                    sb.append(chars[j]);
                }
            }
        }
        return sb.toString();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String text=sc.nextLine();
        char[] chars=uniqueChars(text);
        int[] f=freq(text,chars);
        String[] codes=mapping(chars,f);
        String comp=compress(text,chars,codes);
        String decomp=decompress(comp,chars,codes);
        System.out.println("Original: "+text);
        System.out.println("Compressed: "+comp);
        System.out.println("Decompressed: "+decomp);
    }
}
