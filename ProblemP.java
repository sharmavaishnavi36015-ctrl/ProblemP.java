package Sheet1;

import java.util.Scanner;

public class ProblemP {
     public static void main(String[] args)
    {
        
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
 
        int first_digit = x / 1000;
 
        if (first_digit % 2 == 0)
        {
            System.out.println("EVEN");
        }
        else
        {
            System.out.println("ODD");
        }
    }
}
