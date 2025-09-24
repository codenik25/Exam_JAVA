import java.util.Scanner;

public class multipy_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of value:");
        int n=sc.nextInt();
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        int[] result=new int[n];
        System.out.println("Enter the value of a:");
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("Enter the value of b");
        for(int i=0;i<n;i++){
            arr2[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
             result[i]=arr1[i]*arr2[i];
        }

        System.out.println("multiply a and b we got");
        for(int num:result){
            System.out.println(num);
        }

    }
}
