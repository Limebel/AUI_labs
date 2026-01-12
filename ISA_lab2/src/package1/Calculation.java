package package1;

public class Calculation {
    private final int a;
    private final int result;

    public Calculation(int a) {
        this.a = a;
        result = factorial(a);
    }

    private int factorial(int num) {
        int fact = 1;
        for(int i=num; i>0;  i--) {
            fact = fact * i;
        }
        return fact;
    }

    public int getResult() {
        return result;
    }
}
