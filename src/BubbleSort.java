import java.util.Scanner;

public class BubbleSort {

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

        for(int y=0; y < arr.length - 1; y++) {

            for (int z=0; z < arr.length - y - 1; z++) {

                if(arr[z] > arr[z+1]) {
                    System.out.print("Before " + y + z + " ");
                    printArr(arr);

                    int temp = arr[z];
                    arr[z] = arr[z+1];
                    arr[z+1] = temp;

                    System.out.print("After ");
                    printArr(arr);
                }
            }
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
