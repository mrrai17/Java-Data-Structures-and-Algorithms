package OOPs;

class ArrayList{
    int[] arr;
    int idx = 0;
    int size = 0;
    ArrayList(int capacity){
        arr = new int[capacity];
    }
    void add(int ele){
        if(idx == arr.length){
            int[] arr2 = new int[arr.length*2];
            for(int i = 0; i < arr.length; i++){
                arr2[i] = arr[i];
            }
            arr = arr2;
        }

        arr[idx++] = ele;
        size++;

    }
    int capacity(){
        return arr.length;
    }

    void display(){
        for(int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    int get(int index){
        return arr[index];
    }

}
public class OwnArrayList {
    public static void main(String[] args) {
        ArrayList arr = new ArrayList(2);
        arr.add(10); arr.add(20); arr.add(30);

        System.out.println(arr.size);
        arr.display();
        System.out.println(arr.get(1));

    }
}
