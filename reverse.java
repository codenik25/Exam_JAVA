// import java.util.Scanner;

// public class reverse {
//         public static void main(String[] args){
//             Scanner sc=new Scanner(System.in);
//             String inputvalue=sc.nextLine();
//             String reversestring= new StringBuilder(inputvalue).reverse().toString();

//             System.out.println(reversestring);

//         }
// }

import java.util.Scanner;

public class reverse{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String inputvalue=sc.nextLine();
        String reverse="";

        for(int i=inputvalue.length()-1;i>=0;i--){
            reverse=reverse+inputvalue.charAt(i);
        }
        System.out.println(reverse);
    }
}