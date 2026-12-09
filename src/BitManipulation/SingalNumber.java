package BitManipulation;

public class SingalNumber {

    public static int singalNum(int[] arr){
        int xor = 0;
        for(int ele : arr){
            xor = xor ^ ele;
        }
        return xor;
    }
    public static void main(String[] args) {
        int[] arr = {1, 4, 1, 2, 3, 5, 4, 5, 3};
        System.out.println(singalNum(arr));
    }
}
