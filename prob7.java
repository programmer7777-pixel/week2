import java.util.Scanner;
public class prob7 {
    static int PIN=1234;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int attempts = 3;
        int pin;

        System.out.print("Please enter your PIN:");
        while (attempts!=0) {
            pin = input.nextInt();

            if (pin == PIN) {
                System.out.println("Access granted");
                return;
            }
            attempts--;

            if(attempts==0){
                System.out.println("No attempts left. Card blocked");
            }else{
                System.out.print("Incorrect PIN. You have " + attempts + " left. Re-enter:");
            }
        }
    }
}
