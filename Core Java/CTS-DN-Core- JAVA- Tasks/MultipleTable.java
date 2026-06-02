import java.util.*;
public class MultipleTable {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=s.nextInt();
        System.out.println("Multiplication Table of "+num);
        for(int i=1;i<=10;i++){
            System.out.println(i+"x"+num+"="+(num*i));
        }
    }    
}

