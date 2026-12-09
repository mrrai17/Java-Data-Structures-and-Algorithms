package JavaBasics;

import java.util.*;

public class CumpositeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number :- ");
        int n = sc.nextInt();

        boolean flag = true;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                flag = false;
                break;
            }
        }
        if(n == 1) System.out.println("Neither composite nor prime");
        else if(flag == false) System.out.println("Composite Number");
        else System.out.println("Prime Number");

    }
}
