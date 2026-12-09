package BitManipulation;

public class CheckKthBit {

    public static boolean check(int n, int k){
        return ((n >> k) % 2 == 1);

    }
    public static void main(String[] args) {
        int n = 500;
        int k = 3;

        System.out.println(check(n, k));
    }
}
