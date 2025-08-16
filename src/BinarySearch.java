// Java implementation of recursive Binary Search 
class BinarySearch {
    // Returns index of x if it is present in arr[l.. 
    // r], else return -1 
    private int binarySearch(int arr[], int l, int r, int x)
    {
        if (r >= l) {
            int mid = l + (r - l) / 2;

            // If the element is present at the 
            // middle itself 
            if (arr[mid] == x)
                return mid;

            // If element is smaller than mid, then 
            // it can only be present in left subarray 
            if (arr[mid] > x)
                return binarySearch(arr, l, mid - 1, x);

            // Else the element can only be present 
            // in right subarray 
            return binarySearch(arr, mid + 1, r, x);
        }

        // We reach here when element is not present 
        // in array 
        return -1;
    }

    private int binarySearchIteratively(int[] arr, int low, int high, int search) {

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (search == arr[mid])
                return mid;
            else if (search > arr[mid])
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    // Linear time O(M+N) in a M*N matrix
    private void searchInSorted2DArray(int arr[][], int left, int right, int size, int search) {

        while (left < size && right > 0) {

            if (arr[left][right] == search) {
                System.out.println("Element available " + left + " " + right);
                break;
            }

            if (search > arr[left][right])
                left++;
            else
                right--;
        }
    }

    // Driver method to test above 
    public static void main(String args[])
    {
        BinarySearch ob = new BinarySearch();
        int arr[] = { 2, 3, 4, 10, 40 };
        int n = arr.length;
        int x = 10;
        int result = ob.binarySearch(arr, 0, n - 1, x);
        if (result == -1)
            System.out.println("Element not present");
        else
            System.out.println("Element found at index " + result);

        int res = ob.binarySearchIteratively(arr, 0, arr.length - 1, 4);
        System.out.println(res);

        int arr2D[][] = {{1,2,3,4},
                        {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};

        ob.searchInSorted2DArray(arr2D, 0, arr2D.length - 1, arr2D.length, 15);
    }
} 