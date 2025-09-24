import java.util.Scanner;

public class largest {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[3];
        System.out.println("Enter the value:");
        for(int i=0;i<3;i++){
            arr[i]=sc.nextInt();
        }
        int max=(arr[0]>arr[2])?arr[0]:arr[2];
        System.out.println("Largest number is:"+max);

    }
}
