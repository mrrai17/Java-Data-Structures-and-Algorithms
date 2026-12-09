package OOPs;

class fraction{
    int num;
    int den;

    fraction(int num, int den){
        this.num = num;
        this.den = den;
    }

    void print(){
        System.out.println(num + "/" + den);
    }

    void add(fraction f){
        num = num*f.den + den*f.num;
        den = den*f.den;
    }
}

public class FractionalClass {
    public static void main(String[] args) {
        fraction f1 = new fraction(17, 19);
        f1.print();
        fraction f2 = new fraction(4, 9);
        f1.add(f2);
        f1.print();

    }
}
