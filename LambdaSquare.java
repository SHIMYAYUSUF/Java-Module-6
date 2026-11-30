interface Square {
    int calculate(int n);
}

public class LambdaSquare {

    public static void main(String[] args) {

        Square obj = n -> n * n;

        System.out.println("Square of 5: " + obj.calculate(5));
        System.out.println("Square of 8: " + obj.calculate(8));
    }
}