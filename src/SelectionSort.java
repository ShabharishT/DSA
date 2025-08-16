import java.util.Scanner;

public class SelectionSort {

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

        for(int y=0; y < arr.length - 1 ; y++) {

            int min = y;

            for (int z = y+1; z < arr.length; z++) {

                if(arr[z] < arr[min]) {
                    min = z;
                }
            }

            int temp = arr[y];
            arr[y] = arr[min];
            arr[min] = temp;
        }

        System.out.println("Sorted output ");
        for(int d: arr) {
            System.out.println(d);
        }
    }

}
