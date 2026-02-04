import java.util.Scanner;
public class prob3 {
    public static void main(String[] args){
          Scanner input=new Scanner(System.in);

          System.out.print("Enter the seconds:");
          int seconds=input.nextInt();

          int hours=seconds/3600;
          seconds%=3600;

          int minutes=seconds/60;
          seconds%=60;

          System.out.println(hours+" hours "+minutes+" minutes "+seconds+" seconds");
    }
}