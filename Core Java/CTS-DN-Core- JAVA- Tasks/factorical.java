import java.util.Scanner;
public class factorical {
    public static void main(String[] args) {
        Scanner s = new Scanner (System.in);
        System.out.println("Enter a number to calculate its factorial: ");
        int num = s.nextInt();
        int fact=1;
        while(num>=1){
            fact=fact*num--;
        }
        System.out.println("Factorial of the number is: " + fact);
    }
}
