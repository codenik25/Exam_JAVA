public class swap {
    public static void main(String[] args){
        int a=10;
        int b=20;
        System.out.println("Before Swapping :"+a+"and"+b);
        a+=b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping:"+a+"and"+b);
    }
}
