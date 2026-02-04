import java.util.Scanner;
public class prob6 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

        System.out.print("Enter the weight of the package:");
        int weight=input.nextInt();

        if(weight<=2){
            System.out.println("Cost: $5.00");
        }else if(weight<=10){
            System.out.println("Cost: $10.00");
        }else{
            double w=weight-10;
            double cost=10.00+w*2.00;
            System.out.printf("Cost: $%.2f",cost);
        }
    }

}
