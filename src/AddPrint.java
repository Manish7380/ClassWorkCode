import java.util.Scanner;
public class AddPrint {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your address:");
        String str = input.next();
        System.out.println("Your address is " + str);
        System.out.print("Enter your second address:");
        String str1 = input.next();
        System.out.println("Your address is " + str1);
        System.out.print("Enter your third address:");
        String str2 = input.next();
        System.out.println("Your address is " + str2);
    }
}
