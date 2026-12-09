package BitManipulation;

public class CheckPowerOfTwo {

    public static boolean approachOne(int n){
        if(n == 0) return false;
        if(n == 1) return true;
        if(n % 2 == 1) return false;
        return approachOne(n / 2);
    }

    public static boolean approachTwo(int n){
        if(n == 0) return false;
        while(n > 1){
            if(n % 2 == 1) return false;
            n /= 2;
        }
        return true;
    }

    public static boolean approachThree(int n){
        return ((n & (n - 1)) == 0);
    }
    public static void main(String[] args) {
        int n = 512;
        System.out.println(approachOne(n));
        System.out.println(approachTwo(n));
        System.out.println(approachThree(n));

    }
}
