import java.util.Scanner;
public class EvenOddBit {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number :");
        int n = input.nextInt();
        if((n & 1) == 1 ){
            System.out.println("Your given  number is odd");
        }
        else{
            System.out.println("Your given number is even");
        }
    }
}
