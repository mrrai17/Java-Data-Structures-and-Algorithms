package JavaBasics;

import java.util.*;

public class reverseNumber {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number :- ");
        int n = sc.nextInt();

        int reverseNum = 0;
        while(n > 0){
            int rem = n % 10;
            reverseNum = reverseNum * 10 + rem;
            n /= 10;
        }
        System.out.print("Reversed Number := " + reverseNum);
    }
}
