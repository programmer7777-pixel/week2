import java.util.Scanner;
public class prob4 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your age:");
        int age=input.nextInt();
        if(age<0){
            System.out.println("Invalid age entered");
        }

        if(age<=12){
            System.out.println("Ticket price: $7");
        }else if(age<=17){
            System.out.println("Ticket price: $10");
        }else if(age<=64){
            System.out.println("Ticket price: $15");
        }else{
            System.out.println("Ticket price: $10");
        }
    }
}
