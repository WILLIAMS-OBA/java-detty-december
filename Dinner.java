import java.util.Scanner;

public class Dinner{

	public static void main(String[] args){
	
		Scanner williams = new Scanner(System.in);
		
		System.out.print("Enter number of successful deliveries: ");
        int deliveries = williams.nextInt();

		System.out.println(percel(deliveries));
	
	
	}
	public static int percel(int deliveries){
	
		int amountPerParcel =0;

	
		if (deliveries < 50) {
            amountPerParcel = 160;
        } 
        else if (deliveries <= 59) {
            amountPerParcel = 200;
        } 
        else if (deliveries <= 69) {
            amountPerParcel = 250;
        } 
        else {
            amountPerParcel = 500;
        }

        int basePay = 5000;

        int wage = (deliveries * amountPerParcel) + basePay;
        
        return wage;

	
	
	
	
	
	
	}


}


