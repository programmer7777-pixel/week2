import java.util.Scanner;
public class porb10 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

        System.out.println("Deposit is $1000");
        double deposit=1000;
        System.out.print("Enter the number of years:");
        int years=input.nextInt();

        for(int i=1; i<=years; i++){
            deposit=deposit*1.05;
            System.out.print("Year "+i);
            System.out.printf(": %.2f", deposit);
            System.out.println();

        }
    }
}
