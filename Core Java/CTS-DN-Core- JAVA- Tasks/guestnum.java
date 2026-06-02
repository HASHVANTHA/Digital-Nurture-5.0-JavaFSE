import java.util.Scanner;
public class guestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secret= (int)(Math.random() * 100);
        System.out.println("The secret number is generated between 0 and 100.");
        System.out.print("Enter the number of guests(0 to exit): ");
        int guests = sc.nextInt();
        while(true){
            if(guests==0){
                System.out.println("Exiting the game. The secret number was: " + secret);
                break;
            }
            if(guests==secret){
                System.out.println("Congratulations! You guessed the secret number.");
                break;
            }
            else if(guests<secret){
                System.out.println("Too low! Try again.");
            }
            else{
                System.out.println("Too high! Try again.");
            }
            System.out.print("Enter the number of guests: ");
            guests = sc.nextInt();
        }
    }
}