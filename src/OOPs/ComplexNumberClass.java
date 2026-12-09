package OOPs;


class complexNumber{
    int x;
    int y;

    complexNumber(int x, int y){
        this.x = x;
        this.y = y;
    }

    void print(){
        if(y >= 0) System.out.println(x+ " + " +y+"i");
        else System.out.println(x+ " - " +(-y)+"i");
    }

}

public class ComplexNumberClass {
    public static void main(String[] args) {
        complexNumber nm = new complexNumber(2, 17);
        complexNumber nnm = new complexNumber(9, -17);
        nm.print();
        nnm.print();
    }
}
