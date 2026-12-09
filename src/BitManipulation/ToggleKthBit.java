package BitManipulation;

public class ToggleKthBit {

    public static int toggle(int n, int k){
        return n ^ (1 << k);
    }
    public static void main(String[] args) {
        int n = 500;
        int k = 3;
        System.out.println(toggle(n, k));


    }
}
