public class TestClass {
    public static void main(String[] args) {
        EvenCounter ec = new EvenCounter();
        int[] arr = {3, 6, 4, 7};
        System.out.println("Count of even numbers: " + ec.countEven(arr, 0));
    }
}
