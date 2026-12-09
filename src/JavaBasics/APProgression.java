package JavaBasics;

import java.util.*;

public class APProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();

//        for(int i = 2; i <= 3 * n - 1; i += 3){
//            System.out.print(i + " ");
//        }
//
//        // Using Third Variable :-
//        int a = 4, d = 6;
//        for(int i = 1; i <= n; i++){
//            System.out.print(a + " ");
//            a += d;
//        }

//        for (int i = 99; i > 0; i -= 4) {
//            System.out.print(i + " ");
//        }

//        int n = 25;
        int x = 99, z = 4;

        for (int i = 1; i <= n; i++) {
            if (x <= 0) break;
            System.out.print(x + " ");
            x -= z;
        }
    }
}
