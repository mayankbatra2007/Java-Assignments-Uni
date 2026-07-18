// The secret number is 27. The user has 5 attempts to guess it. Print Too Low, Too High, or
// Congratulations accordingly. If not guessed within five attempts, print Better Luck Next Time
import java.util.Scanner;
public class descriptive4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int guess_count = 0;
        while(guess_count < 5){
            int guess_no = sc.nextInt();
            if(guess_no == 27){
                System.out.println("Congratulations! You guessed it.");
                break;
            }
            else if(guess_no < 27){
                System.out.println("Too Low");
                guess_count++;
            }
            else if(guess_no > 27){
                System.out.println("Too Large");
                guess_count++;
            }
        }
        if(guess_count == 5){
            System.out.println("better luck next time");
        }
        sc.close();
    }
}
