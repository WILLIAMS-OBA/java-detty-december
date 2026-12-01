import java.util.Scanner;

public class Lunch{

	public static void main (String[] args){
	
	Scanner semicolon = new Scanner(System.in);
	
	int[] number = new int[15];
	int index=1;
		for(; index <number.length; index++){
	
			number[index] = semicolon.nextInt();	
			 if (number[index]==22)
				break;
		}
		for(int count = 0; count <number.length; count++){
			for(int star = 1; star<= number[count]; star++){
			if(number[count] > 15){
				continue;
			}
			
			else{
			System.out.print("*");
			}
			}
			System.out.println();
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			/*while (number != 22 && count !=15){
			
				System.out.print("Enter number of choice(Between 1-15): ");
				number = Semicolon.nextInt();
				numberHold =number[count];
				count++;
			}
			for(int index = 1; index <= number; index++){
			
				System.out.print("*".repeat(count));	
				
				System.out.print("Williams");	
			}
			System.out.print(numberHold);
			**/
			
		/**	for(int index = 0;index <= 15; index ++){
			System.out.print("Enter number of choice(Between 1-15): ");
			number = Semicolon.nextInt();
			
			if(number == 22)
				break;
			else if (number > 15){
			index--;
			}
			else if(number <= 15 && number >0 && number != 22){
			
				
			
			}
		
			}
			for(int count = 1; count <= number; count ++){
				
				System.out.println("*");
			
				
				
				}
							System.out.println("ggg");
	*/
	/*
	
	while (number != 22){
	
		System.out.print("Enter number (between 1-15): ");
		
		int number = Semicolon.nextInt();
		
		
		
		if (number <15 && number >0){
		
		for int	
		
		
		
		}
	
	
	}
	
	
	**/
	
	
	}
	
	
}
