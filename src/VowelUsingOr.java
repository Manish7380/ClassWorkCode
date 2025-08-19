import java.util.Scanner;
public class VowelUsingOr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your number");
        char ch = input.next().charAt(0);
        if(ch =='a' || ch =='e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' ||ch =='I' || ch =='E' || ch == 'O' || ch == 'U' ){
            System.out.println(" Given character is vowel");
        }
        else{
            System.out.print("Given character is consonant");
        }

    }
}
