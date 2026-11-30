class Display<T> {

    T value;

    Display(T value) {
        this.value = value;
    }

    void show() {
        System.out.println("Value: " + value);
    }
}

public class GenericsDemo {

    public static void main(String[] args) {

        Display<Integer> obj1 = new Display<>(100);
        Display<String> obj2 = new Display<>("Hello Java");
        Display<Double> obj3 = new Display<>(25.5);

        obj1.show();
        obj2.show();
        obj3.show();
    }
}