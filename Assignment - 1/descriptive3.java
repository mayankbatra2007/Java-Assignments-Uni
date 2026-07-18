// Accept Start and End as input and print all prime numbers in the given range (inclusive).
import java.util.Scanner; 
public class descriptive3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int st = sc.nextInt();
        int end = sc.nextInt();

        for(int i = st; i <= end; i++){
            boolean isPrime = true;
            for(int j = 2; j < i; j++){
                if(i % j == 0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime == true){
                System.out.println(i);
            }
        }

        sc.close();
    }
}
