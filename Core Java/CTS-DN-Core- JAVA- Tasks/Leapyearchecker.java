import java.util.*;
public class Leapyearchecker {
    public static void main(String[]ags){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        if((year % 4==0 && year % 100!=0) || (year % 400==0)){
            System.out.println("Its a Leap Year");
        }
        else{
            System.out.println("Its not a Leap Year");
        } 
}
}