import java.util.Scanner;

public class RockPaperScissors {

	public static void main(String[] args) {
		int userScore = 0;
		int computerScore = 0;
		boolean start = false;
		Scanner sc = new Scanner(System.in);
		
		while(start == false) {
		System.out.println("Welcome To Rock, Paper, Scissors Type Play To Start: ");
		String st = sc.nextLine();
		if (st.equalsIgnoreCase("Play")) {
			start = true;
		} else System.out.println("Tell me when your ready!");
		}
	
			while (computerScore <= 5 && userScore <= 5)  {
				int rps = (int)(Math.random() * 3); // Computer picks Rock, Paper, or Scissors
				System.out.print("Now pick Rock == 1, Paper == 2, or Scissors == 3: "); 
		int userChoice = sc.nextInt();
		
		
		if (userChoice == 1 && rps == 0 ) { // if User picks Rock
			System.out.println("Draw " + computerScore + " - " + userScore);
		} else if (userChoice == 1 && rps == 1 ) {
			computerScore += 1;	
			System.out.println("Computer Wins " + computerScore + " - " + userScore);
				
		} else if (userChoice == 1 && rps == 2 ) {
				userScore += 1;
				System.out.println("userWins " + userScore + " - " + computerScore);
		} 
				
		if (userChoice == 2 && rps == 1 ) { // if User picks Paper
					System.out.println("Draw " + computerScore + " - " + userScore);
				
				}   else if (userChoice == 2 && rps == 0) {
					userScore += 1;
					System.out.println("userWins " + userScore + " - " + computerScore);
			
		        }   else if (userChoice == 2 && rps == 2) {
						computerScore += 1;
		        	System.out.println("Computer Wins " + computerScore + " - " + userScore);
		        }
		        
				if (userChoice == 3 && rps == 0) {
					computerScore += 1;
					System.out.println("Computer Wins " + computerScore + " - " + userScore);
				} else if (userChoice == 3 && rps == 1) {
					userScore += 1;
					System.out.println("userWins " + userScore + " - " + computerScore);
				} else if (userChoice == 3 && rps == 2) {
					System.out.println("Draw " + computerScore + " - " + userScore);
				} 
}				
}
}
