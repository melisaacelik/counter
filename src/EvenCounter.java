public class EvenCounter {
    int countEven(int[] arr, int index) {

        if (index == arr.length)
            return 0;


        if (arr[index] % 2 == 0)
            return 1 + countEven(arr, index + 1);
        else
            return countEven(arr, index + 1);
    }
}