import java.util.Scanner;
public class GuessLunch{

	public static void main(String[] args){
		
		Scanner williams = new Scanner(System.in);
		
		int number = 0;
		
		int secret = 16+1;
		
		while(number != secret){
		
			System.out.println("Guess the secret number:  ");

			number = williams.nextInt();
			
				if (number > secret){
				
				System.out.println("Too high (Try again Oga ! ! !)");
				
				System.out.println("Guess the secret number:  ");

				number = williams.nextInt();
				}
				
				else if (number < secret){
				
				System.out.println("Too low (Try again Oga ! ! !)");
				
				System.out.println("Guess the secret number:  ");

				number = williams.nextInt();
				}
			
		}
		
		if (number == secret)
			System.out.println("CORRECT GUY ! ! !");
		
		
		
	
	
	
	
	
	}














}
