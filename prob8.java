public class prob8 {
    public static void main(String[] args){
        int pop=100000;
        int year=1;
        while(pop<=200000){
            pop=pop*105/100;
            System.out.println("Year"+year+":"+pop);
            year++;
        }
        System.out.println("It will take "+year+" years to double");
    }
}
