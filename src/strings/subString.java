package strings;



public class subString {
    public static void main(String[] args) {
       // String s = "abcdef";
       // System.out.println(s.substring(1));
        //System.out.println(s.substring(1,4));
        //System.out.println(s.substring(2,2));
        //System.out.println(s.substring(0,5));
        //System.out.println(s.substring(0,7));
        String s="abcds";
        for (int i = 0; i <s.length() ; i++) {
            for (int j = i+1; j <s.length() ; j++) {
                System.out.println(s.substring(i,j));

            }


        }
    }


}
