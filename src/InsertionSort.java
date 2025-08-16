import java.util.Scanner;

public class InsertionSort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the length");
        int count = scanner.nextInt();
        System.out.println("Enter the numbers");
        int arr[] = new int[count];

        int start = 0;
        while(scanner.hasNext()) {
            arr[start] = scanner.nextInt();
            start++;
            if(start==arr.length) break;
        }

        for(int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            for (; j >= 0 && arr[j] > key; j--) {

                arr[j + 1] = arr[j];
            }

            arr[j + 1] = key;
        }

        System.out.println("Sorted output ");
        for(int d: arr) {
            System.out.println(d);
        }
    }

    static void printArr(int arr[]) {
        for(int d: arr) {
            System.out.print(d + " ");
        }
        System.out.println();
    }

}
