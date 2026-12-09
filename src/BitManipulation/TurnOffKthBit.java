package BitManipulation;

public class TurnOffKthBit {
    public static int check(int n, int k){
        return n & (~(1 << k));
    }
    public static void main(String[] args) {
        int n = 500;
        int k = 3;

        System.out.println(check(n, k));

    }
}
