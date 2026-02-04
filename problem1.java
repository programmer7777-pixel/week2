import java.util.Scanner;
public class problem1 {
    static double TIP=5;
    static double TAX_RATE=1.08;
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the quantity of cappucinos($4.50 each):");
        int cap=input.nextInt();
        System.out.print("Enter the quantity of muffins($3.00 each):");
        int muf=input.nextInt();

        double total=(4.5*cap+3.0*muf)*TAX_RATE+TIP;
        System.out.printf("Tota: %.2f", total);
        input.close();
    }
}
