package Strings;

import java.util.*;

public class isPalindrome {

    public static boolean isPalindromeFunction(String str){
        int st = 0, end = str.length() - 1;
        while(st <= end){
            if(str.charAt(st) != str.charAt(end)){
                return false;
            }
            st++;
            end--;

        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String : ");
        String str = sc.nextLine();
        System.out.println(isPalindromeFunction(str));

    }
}
