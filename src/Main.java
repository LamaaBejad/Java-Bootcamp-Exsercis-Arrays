import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // ==========================================================
        // 1. Write a Java program to test if the first and the last
        //    element of an array of integers are same.
        //    The length of the array must be greater than or equal to 2.
        //    Test Data: array = 50, -20, 0, 30, 40, 60, 10
        //    Sample Output: false
        // ==========================================================
        int[] numbers = {50, -20, 0, 30, 40, 60, 10};

        if (numbers.length >= 2) {
            boolean same = numbers[0] == numbers[numbers.length - 1];
            System.out.println(same);
        }

        // ==========================================================
        // 2. Write a Java program to find the numbers greater than
        //    the average of the numbers of a given array.
        //    Original Array: [1, 4, 17, 7, 25, 3, 100]
        //    Expected Output: The average of the said array is: 22.0
        //    The numbers in the said array that are greater than the
        //    average are: 25 100
        // ==========================================================
        int[] numbers1 = {1, 4, 17, 7, 25, 3, 100};
        int sum = 0;
        for (int num : numbers1) {
            sum += num;
        }
        double average = (double) sum / numbers1.length;

        System.out.println("The average of the said array is: " + average);

        System.out.print("The numbers greater than the average are: ");
        for (int num : numbers1) {
            if (num > average) {
                System.out.print(num + " ");
            }
        }
        System.out.println();

        // ==========================================================
        // 3. Write a Java program to get the larger value between
        //    first and last element of an array of integers.
        //    Original Array: [20, 30, 40]
        //    Sample Output: Larger value between first and last element: 40
        // ==========================================================
        int[] number2 = {20, 30, 40};
        System.out.println("Original array: " + Arrays.toString(number2));

        int first = number2[0];
        int last = number2[number2.length - 1];
        int larger;
        if (first > last) {
            larger = first;
        } else {
            larger = last;
        }
        System.out.println("Larger value between first and last element: " + larger);

        // ==========================================================
        // 4. Write a Java program to swap the first and last elements
        //    of an array and create a new array.
        //    Original Array: [20, 30, 40]
        //    Sample Output: New array after swapping the first and
        //    last elements: [40, 30, 20]
        // ==========================================================
        int[] number3 = {20, 30, 40};
        System.out.println("Original array: " + Arrays.toString(number3));

        // create a new ArrayList and copy all elements into it
        ArrayList<Integer> newList = new ArrayList<>();
        for (int num : number3) {
            newList.add(num);
        }

        int lastIndex = newList.size() - 1;
        newList.set(0, number3[number3.length - 1]);
        newList.set(lastIndex, number3[0]);

        System.out.println("New array after swapping the first and last elements: " + newList);

        // ==========================================================
        // 5. Write a program that places the odd elements of an array
        //    before the even elements.
        //    Original Array: [2,3,40,1,5,9,4,10,7]
        //    Sample Output: [3,1,5,9,7,2,40,4,10]
        // ==========================================================
        int[] arr = {2, 3, 40, 1, 5, 9, 4, 10, 7};
        int[] result = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                result[index] = arr[i];
                index++;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                result[index] = arr[i];
                index++;
            }
        }
        System.out.println(Arrays.toString(result));

        // ==========================================================
        // 6. Write a program that test the equality of two arrays.
        //    [2,3,6,6,4] [2,3,6,6,4]
        //    Sample Output: true
        // ==========================================================
        int[] number5 = {2, 3, 6, 6, 4};
        int[] number6 = {2, 3, 6, 6, 4};

        boolean m = Arrays.equals(number5, number6);
        System.out.println(m);
    }
}