// A Strong Number is a number equal to the sum of the factorials of its digits. Accept Start and End
// and print all Strong Numbers in the range
import java.util.Scanner;
public class descriptive5 {
    public static void main(String args[]){
        Scanner sc =  new Scanner(System.in);
        int s = sc.nextInt();
        int e = sc.nextInt();
        
        for(int i = s; i <= e; i++){
            int temp = i;
            int sum = 0;
            while(temp != 0){
                int d = temp % 10;
                int f = 1;
                for(int j = 1; j <= d; j++){
                    f *= j;
                }
                sum += f;
                temp /= 10;
            }
            if(sum == i){
                System.out.println(i);
            }
        }
        sc.close();
    }
}
