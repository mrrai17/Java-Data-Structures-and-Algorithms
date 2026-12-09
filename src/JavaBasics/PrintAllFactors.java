package JavaBasics;

import java.util.*;

public class PrintAllFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number :");
        int m = sc.nextInt();

        for(int i = 1; i <= Math.sqrt(m); i++){
            if(m % i == 0){
                System.out.print(i + " ");
                if(i != m/i)System.out.print(m/i + " ");
            }
        }
    }
}


