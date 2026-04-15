package strings;
import java.util.*;
public class toggle {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     StringBuilder str= new StringBuilder(sc.nextLine());
        System.out.println(str);
        //toggle code
        for (int i = 0; i <str.length() ; i++) {
            //check whether our letter is in uppercase or lowercase
            boolean flag=true;//it means uppercase
            char ch=str.charAt(i);
            if(ch==' ') continue;
            int ascii=(int)ch;
            if(ascii>=90) flag=false;
            if(flag==true){
                //pehle se capital hai
                ascii+=32;
                char dh=(char)ascii;
                str.setCharAt(i,dh);
            }
            else{
                ascii-=32;
                char dh=(char)ascii;
                str.setCharAt(i,dh);
            }
        }
        System.out.println(str);
    }
}
