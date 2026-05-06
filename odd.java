import java.util.Scanner;
class odd {
    public static void main(String args[])
    {
        int num;
        Scanner s=new Scanner(System.in);
        num=s.nextInt();
        if(num%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
}
