// Write a Java program that takes an integer N and prints multiplication tables from 1 to N. Each table
// should be printed up to 10
import java.util.Scanner;
public class descriptive2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= 10; i++){
            System.out.println(n + " x " + i + " = " + (n*i));
        }

        sc.close();
    }
}
