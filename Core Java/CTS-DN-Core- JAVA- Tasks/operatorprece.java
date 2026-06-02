import java.util.Scanner;
public class operatorprece {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1=sc.nextInt();
        System.out.print("Enter second number: ");
        int num2=sc.nextInt();
        System.out.print("Enter third number: ");     
        int num3=sc.nextInt();
        int result = num1 + num2 * num3; // Multiplication has higher precedence than addition
        System.out.println("Result: " + result);
        int result2 = (num1 + num2) * num3; // Parentheses change the order of evaluation
        System.out.println("Result with parentheses: " + result2);
        int result3 = num1 + (num2 * num3); // Parentheses do not change the order of evaluation
        System.out.println("Result with parentheses around multiplication: " + result3);
        float result4 = num1 / num2 + num3;
        System.out.println("Result with division and addition: " + result4);
}
}