import java.util.Scanner;
class string2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        int length = str.length();
        int flag = 1;  
        for(int i = 0; i < length / 2; i++) {
            if(str.charAt(i) != str.charAt(length - 1 - i)) {
                flag = 0;   
                break;
            }
        }
        if(flag == 1) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}