import java.util.Scanner;
public class problem2 {
    static double DISTANCE=570;
    public static void main(String[] args){
        System.out.println("Distance: "+DISTANCE);
        double fuel=DISTANCE/100*8.5;
        System.out.println("Fuel needed: "+fuel);
        double cost=fuel*12500;
        System.out.print("Total price: "+cost);

    }
}
