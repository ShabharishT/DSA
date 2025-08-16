import java.util.*;
import java.util.ArrayList;

public class ArrayExamples {

    public static void main(String[] args) {
        multiplyAllExceptItsPosition();

        multipleAllExceptItsPositionWithoutDivision();

        primeToComposite();

        missingNumberInASeries();

        missingNumberInASeriesUsingBinarySearch();

        System.out.println("Missing number using XOR " + missingNumberInASeriesUsingXOR());

        findDuplicates();

        findDuplicatesUsingO_n();

        removeDuplicates();

        removeDuplicatesInConstantSpaceInASortedArray();

        sumOf2NumbersInArrayEqualsGivenNumber();

        System.out.println("Pair available in an unsorted array ? " +sumOf2NumbersInArrayEqualsGivenNumberNotSorted());

        sumOf2NumbersEqualsSumOfRestOfArray();

        sumOfSquareOf2NumbersEqualsSquareOfAnother();

        int arr[] = {1,2,3,4,5};
        System.out.println("Sum within the range " + sumWithinAGivenRange(arr, 1, 4));

        int maxSum[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        System.out.println("Max sum of a contiguous subarray " + maxSumInAContiguousSubArray(maxSum));

        sumOf2ElementsClosestToZero();

        sumOf2ElementsClosestToZeroUsingBinarySearch();

        subArrayExistsWithSumEqualsZero();

        sumOf3NumbersEqualsGivenNumber();

        arrayRotation();

        System.out.println("Search in a rotated array is found ? " +searchInARotatedArray(new int[]{10,15,2,3,4,6,8,9}, 10));

        elementOccurringOddNumberOfTimes();

        elementOccurringOddNumberOfTimesUsingXOR();

        singleMissingNumber();

        separateEvenOddNumbers();

        majorityNumber();

        print2DArray();

        int row1 = 4, col1 = 3, row2 = 3, col2 = 4;

        int A[][] = { { 1, 1, 1 },
                { 2, 2, 2 },
                { 3, 3, 3 },
                { 4, 4, 4 } };

        int B[][] = { { 1, 1, 1, 1 },
                { 2, 2, 2, 2 },
                { 3, 3, 3, 3 } };

        multiplyMatrix(row1, col1, A,
                row2, col2, B);

        int shuffleArray[] = shuffleArray();
        System.out.println("Shuffling an array " + Arrays.toString(shuffleArray));

        int runningSum[] = runningSum();
        System.out.println("Running sum " + Arrays.toString(runningSum));

        System.out.println("Is number power of 2 ? " + isNumberPowerOf2(18));

        System.out.println("Index of 1 in an infinite sorted array " + findIndexOf1InInfinite0s1s());

        sortArrayUsingPriorityQueue();

        int arr2[] = {1,1,0,1,0,0,0,1,0};
        sort0sAnd1s(arr2);
        System.out.println("Sort 0s 1s " + Arrays.toString(arr2));

        int arr1[] = {2,2,1,2,0,0,2,1,2,1,1};
        sort0s1s2sDutchFlagNationalProblem(arr1);
        System.out.println("Sort 0s 1s 2s " + Arrays.toString(arr1));

        int arr3[] = {6,0,2,3,0,8,0,0,9};
        pushZerosToEnd(arr3);
        System.out.println("Zeros pushed to end " + Arrays.toString(arr3));

        System.out.println("Smallest positive element that does not occur in input " +
                findSmallestPositiveNumberNotOccurringInInoutArray(new int[] {1,3,6,2,4,7}));

        findPivotWhenLeftElementsEqualsRightElements();

        find2LargestNumbersInUnsortedArray();

        nonRepeatingSmallestSubArray(new int[]{ 1, 1, 2, 2, 3, 3, 4, 5}, 3);

        merge2SortedArraysInLinearSpace();

        merge2SortedArraysInConstantSpace();

        System.out.println("Maximum rain water trapped is " + trapRainWater(new int[]{3,0,2,0,4}));

        System.out.println("Max profit after selling stock " + maxProfit(new int[] {7,1,5,3,6,4}));

        System.out.println("Combination of arrays with less than or equals to k odd numbers " + subArraysWithKOddNumbers(new int[] {1, 2, 3, 4}, 2));

        System.out.println(marsExploration("SOSSPSSQSSOR"));

        findMedian();

        char grid [][] = {"axmy".toCharArray(),
                          "bgdf".toCharArray(),
                          "xeet".toCharArray(),
                          "bgks".toCharArray()
                         };
        System.out.println("Provided pattern is available in m * n matrix ? " + checkMatchingWordInMCrossNMatrix(grid, 4, 4, "geeks"));

    }

    // Multiply all and divide each element
    private static void multiplyAllExceptItsPosition() {
        // If there are zeros in array, then count zeros
        // Because of there are more than 1 zero, then each element in the array will be zero
        // If there is only one zero, then only that element will contain product of rest of the array.
        int arr[] = {1,2,3,4};
        int res = 1;

        for (int i = 0; i < arr.length; i++) {
            res *= arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = res/arr[i];
        }

        System.out.println(Arrays.toString(arr));
    }

    // Traverse and multiply from left
    // Traverse and multiply from right
    // Update cell left * right
    private static void multipleAllExceptItsPositionWithoutDivision() {

        int arr[] = {2,1,3,4};
        int left = 1;
        int leftArr[] = new int[arr.length];

        //Traverse from left
        for (int i = 0 ; i < arr.length; i++) {
            leftArr[i] = left;
            left = left * arr[i];           // 1 2 2 6
        }

        int right = 1;
        int res[] = new int[arr.length];

        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = right;    // could also be right * leftArr[i] and avoid below loop
            right = right * arr[i];         // 12 12 4 1
        }

        for (int i = 0; i < res.length; i++) {
            res[i] = res[i] * leftArr[i];       // 12 24 8 6
        }

        System.out.println(Arrays.toString(res));
    }

    // For example : Input: [2, 3, 5] Output : [1, 2, 3, 5, 6, 10, 15, 30]
    private static void primeToComposite() {

        int arr[] = {2,3,5};
        int res[] = new int[(arr.length*2) + 2];

        res[0] = 1;
        System.arraycopy(arr, 0, res, 1, arr.length);
        int k = arr.length + 1, count = 1;

        for (int i = 0; i < arr.length; i++) {
            count *= arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            res[k++] = count/arr[i];
        }
        res[k] = count;
        System.out.println(Arrays.toString(res));
    }

    // Alternatively, factorial can be used.
    // Find factorial of n and multiply elements in given array
    // Divide factorial result with array result
    private static void missingNumberInASeries() {
        int arr[] = {1,2,3,4,5,6,8,9,10};
        int res = 0;
        for (int i : arr) {
            res += i;
        }

        int n = 10;
        // (n * (n + 1)) / 2 - Formula for sum series
        int series = (n * (n + 1)) / 2;
        System.out.println("Missing number in the series: " + (series - res));
    }

    private static void missingNumberInASeriesUsingBinarySearch() {
        int arr[] = {1,2,3,4,5,6,7,9,10};

        // Below will work if element 1 is present in the array
/*      int low = 0, high = arr.length - 1, mid = 0;

        while (low <= high) {

            mid = low + (high - low)/2;

            if (arr[mid] != mid + 1 && arr[mid-1] == mid) {
                System.out.println("Missing number in the series : " + (mid + 1));
                break;
            }

            if (arr[mid] == mid + 1) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        } */

        // This solution works even if 1 is not present but n obviously must be present
        int mid;
        int left = 0; int right = arr.length-1;
        while(left <= right){
            mid = (left+right) /2;

            if((arr[mid] - mid) == 1)
                left = mid+1;
            else
                right = mid-1;
        }

        System.out.println("Missing number in the series : " + (arr[left]-1));
    }

    private static int missingNumberInASeriesUsingXOR() {

        int arr[] = {5,2,3,1};
        int X = 0,Y = 0;

        for (int i = 0; i < arr.length; i++)
            X ^= arr[i];

        for (int i = 1; i <= 5; i++)
            Y ^= i;

        return X ^ Y;
    }

    //Brute force approach
    private static void findDuplicates() {

        int arr[] = {1,2,2,3,4,5,5};

        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i< arr.length; i++) {
            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i])+1);
            } else {
                map.put(arr[i], 1);
            }
        }
        Iterator it = map.entrySet().iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println(map.values());

       for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue() > 1) {
                System.out.println("Element: " + entry.getKey() + " repeated " + entry.getValue() + " times");
            }
       }

    }

    // Duplicates when input elements are 0 to n-1
    private static void findDuplicatesUsingO_n() {

        int arr[] = {1,2,2,3}; // 1, 2, 3 are less than arr length 4 so this will work
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int index = arr[i] % n;
            arr[index] += n;             // 2 6 11 5
        }
        // 1 2 2 3
        // 1 6 10 7
        for (int i = 0; i < n; i++)
        {
            // If elements are from 1 to n
//            if (i == 0 && arr[i] > n * 2) {
//                capitalsList.add(n);
//            }
            if (arr[i] > n * 2)
                System.out.println(i + " ");
        }
    }

    private static void removeDuplicates() {

        int arr[] = {2,2,5,3,1,4,5,5};
        Set<Integer> set = new HashSet<>();

        for (int i: arr) {
            set.add(i);
        }

        Iterator<Integer> it = set.iterator();

        System.out.print("Removing duplicates using Set ");

        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }

        System.out.println();
    }

    private static void removeDuplicatesInConstantSpaceInASortedArray() {
        int arr[] = {1,2,2,3,4,4,4};

        int j = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            if (!(arr[i] == arr[i+1])) {
                arr[j++] = arr[i];
            }
        }

        arr[j++] = arr[n-1];

        System.out.print("Removing duplicates using constant space ");
        for (int i = 0; i < j; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    private static void sumOf2NumbersInArrayEqualsGivenNumber() {

        int arr[] = {1,4,6,7,8};       // Must be sorted
        int n = 12;                    // Given number

        int left = 0, right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == n) {
                System.out.println(arr[left] + " and " + arr[right] + " are numbers which makes a sum of " + n);
                break;
            }
            else if (sum < n) {
                left++;
            }

            else {
                right--;
            }
        }
    }

    private static boolean sumOf2NumbersInArrayEqualsGivenNumberNotSorted() {

        int arr[] = {8,1,9,5,6};            //Not sorted
        int n = 15;                         //Given number

        Set<Integer> set = new HashSet<>();

        for (int i : arr) {

            if (set.contains(i)) {
                return true;
            }
            set.add(n - i);            // {7,14,6,10} --> 6 is available
        }
        //Alternatively, below could also be done
        for (int i : arr) {
            set.add(i);
            int numb = n - i;

            if (set.contains(numb)) {
                return true;
            }
        }
        return false;
    }

    // x + y = TotalSum - x - y
    // x + y = TotalSum - (x+y)
    // 2 (x+y) = totalSum
    // x+y = totalSum/2
    private static void sumOf2NumbersEqualsSumOfRestOfArray() {

        int arr[] = {1,5,4,5,5};
        int totalSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }

        if (totalSum % 2 != 0) {
            System.out.println("Sum of arrays is not even, we cannot divide into two parts");
            return;
        }

        totalSum = totalSum/2;

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            int val = totalSum - arr[i];

            if (set.contains(val)) {
                System.out.println("2 elements equals to sum of rest of array " + arr[i] + ", " + val);
                break;
            }
            set.add(arr[i]);
        }
    }

    // (A[i] * A[i]) + (A[j] * A[j]) = (A[k] * A[k])
    private static void sumOfSquareOf2NumbersEqualsSquareOfAnother() {

        int arr[] = {2,4,6,1,3,5};
        List<Integer> list = new ArrayList<>();

        //Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            list.add(arr[i] * arr[i]);
        }

        //If sorted 1 2 3 4 5 6 --> 1 4 9 16 25 36 --> 1 5 14 30 55 91
        for (int i = 0; i < list.size(); i++) {

            for (int j = i + 1; j < list.size(); j++) {

                int sum = list.get(i) + list.get(j);

                if (list.contains(sum)) {
                    int first = (int) Math.sqrt(list.get(i));
                    int second = (int) Math.sqrt(list.get(j));
                    sum = (int) Math.sqrt(sum);

                    System.out.println("Sum of square Elements are " + first + ", " + second + ", " + sum);

                    break;
                }

            }
        }

    }

    private static void sumOf2ElementsClosestToZero() {

        int arr[] = {1, 60, -10, 70, -80, 85};
        int a = 0, b = 1;
        int min = arr[0] + arr[1];

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                int sum = arr[i] + arr[j];
                if (Math.abs(sum) < Math.abs(min)) {
                    min = sum;
                    a = arr[i];
                    b = arr[j];
                }
            }
        }

        System.out.println("2 elements closest to zero are " + a + ", " + b);
    }

    private static void sumOf2ElementsClosestToZeroUsingBinarySearch() {

        int arr[] = {1, 60, -10, 70, -80, 85};
        Arrays.sort(arr);
        System.out.print("Using Binary search ");
        int negativeClosest = Integer.MIN_VALUE, positiveClosest = Integer.MAX_VALUE;
        int left = 0, right = arr.length - 1;
        int a = 0, b = 0, c =0 ,d = 0;

        while (left < right) {

            int sum = arr[left] + arr[right];

            if (sum < 0) {

                if (sum > negativeClosest) {
                    negativeClosest = sum;
                    c = arr[left];
                    d = arr[right];
                }
                left++;
            }
            else if (sum > 0) {

                if (sum < positiveClosest) {
                    positiveClosest = sum;
                    a = arr[left];
                    b = arr[right];
                }
                right--;
            }
            else
                System.out.println("Sum of 2 elements found to be zero " + arr[left] + ", " + arr[right]);
        }

        int closest = Math.abs(negativeClosest) > positiveClosest? positiveClosest : negativeClosest;

        if (closest == positiveClosest) {
            System.out.println("2 elements closest to zero are " + a + ", " + b);
        } else {
            System.out.println("2 elements closest to zero are " + c + ", " + d);
        }

    }

    private static void subArrayExistsWithSumEqualsZero() {

        int arr[] = {4,-3,2,1,6};     // -3 2 1 sums up to 0
        int sum = 0;
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            // Return true in following cases
            // a) Current element is 0
            // b) sum of elements from 0 to i is 0
            // c) sum is already present in hash map --> sum will be available in Set if array elements clashed out to be zero
            if (sum == 0 || arr[i] == 0 || set.contains(sum)) {
                System.out.println("Sub array found with sum equals 0");
                break;
            }
            set.add(sum);
        }
    }

    private static void sumOf3NumbersEqualsGivenNumber() {

        int arr[] = {1,2,4,5,7,1,2,3};
        int K = 16;

        Set<Integer> set = new HashSet<>();
        for (int i: arr) {
            set.add(i);
        }

        for (int i = 0; i < arr.length; i++) {

            for (int j = 1; j<arr.length; j++) {

                int sum = arr[i] + arr[j];
                int diff = K - sum;

                // If there are no duplicates
                // If duplicates are available, then we can avoid the initial 2 conditions
                if (diff != arr[i] && diff != arr[j] && set.contains(diff)) {
                    System.out.println("Sum of 3 numbers are : " + arr[i] + " " + arr[j] + " " + diff);
                    return;
                }
            }
        }
    }

    private static int sumWithinAGivenRange(int arr[], int start, int end) {
        int sum = 0;

        // Usual way -> O(n) and O(1)
//        for (int i = start; i <= end; i++) {
//            sum += arr[i];
//        }
        // 1 2 3 4 5
        int preprocessedArray[] = new int[arr.length];
        preprocessedArray[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            preprocessedArray[i] = preprocessedArray[i-1] + arr[i];     // 1 3 6 10 15
        }

        if (start == 0)
            sum = preprocessedArray[end];
        else
            sum = preprocessedArray[end] - preprocessedArray[start-1];

        return sum;
    }

    // Kadane's algorithm
    private static int maxSumInAContiguousSubArray(int arr[]) {

        // -2, -3, 4, -1, -2, 1, 5, -3
        int max_sum = arr[0], sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (sum < 0)
                sum = 0;
            else if (sum > max_sum)
                max_sum = sum;

            // When all numbers are negative -->
            // Another approach any number which is greatest than zero is the max sum if all are negative
//            sum = Math.max(arr[i], sum+arr[i]);
//            max_sum = Math.max(max_sum, sum);
        }

        return max_sum;
    }

    // {1,2,3,4} by 2 --> {3,4,1,2}
    private static void arrayRotation() {
        int arr[] = {1,2,3,4,5,6};
        int d = 2;             // to rotate elements

        int temp[] = new int[d];

        for (int i = 0; i < d; i++) {
            temp[i] = arr[i];
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if(i < arr.length - d) {
                arr[i] = arr[i + d];
            } else {
                arr[i] = temp[count];
                count++;
            }
        }
        //System.arraycopy(temp, 0, arr, arr.length - d, temp.length);
        System.out.println(Arrays.toString(arr));
    }

    // [6,8,10,13,2,4,5] , target: 4
    private static int searchInARotatedArray(int[] nums, int target) {

        int left = 0, right = nums.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            // Always either one half will be sorted
            //bottom half sorted
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            //upper half sorted
            else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }


    private static void elementOccurringOddNumberOfTimes() {
        int arr[] = {2,1,1,2,3,3,4,4,3};
        //int arr[] = {2,1,2,3,4,3,2};
        int count = 1;

        Arrays.sort(arr);

            for (int i = 1; i < arr.length; i++) {
            if (arr[i-1] == arr[i]) {
                count++;
            } else {
                if (count % 2 == 1) {
                    System.out.println("Element occurring odd number of times : " + arr[i-1]);
                    break;
                }
                count = 1;
            }
        }
    }

    private static void elementOccurringOddNumberOfTimesUsingXOR() {
        int arr[] = {1,2,3,2,3,1,3};
        int x = arr[0];
        for (int i = 1; i < arr.length; i++) {
            x ^= arr[i];
        }
        System.out.println("Element occuring odd number of times using XOR " + x);
    }

    private static void singleMissingNumber() {
        int arr[] = {1,1,2,3,3,2,4,5,5,6,7,6,7};   //4 appears only once
        int x = arr[0];

        for (int i = 1; i < arr.length; i++) {
            x ^= arr[i];
        }
        System.out.println("Element which occurs only once is : " + x);

    }

    private static void separateEvenOddNumbers() {
        int arr[] = {12,26,13,14,5,6,10,3,9};
        //int arr[] = {3,7,6,1,4,9,11,14,16};
        int left = 0, right = arr.length - 1;

        while (left < right) {
            if (arr[left] % 2 == 0) {
                left++;
            } else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                right--;
            }
        }

        System.out.println("Segregated even numbers first and then odd : " + Arrays.toString(arr));
    }

    // Majority number is the number which appears more than n/2 times, where n is length
    // BOYER - MOORE majority vote algorithm
    // Does not work if there is no majority element in the array
    private static void majorityNumber() {

        int arr[] = {7,7,7,6,1,7,7,7,7,2,2};
        int count = 1, element = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (count == 0) {
                element = arr[i];
                count = 1;
            } else if (element == arr[i]) {
                count++;
            } else {
                count--;
            }
        }

        System.out.println("Majority Element " + element);

    }

    private static void print2DArray() {
        int matrix[][] = {{1,2,3,4},
                            {5,6,7,8},
                                {9,10,11,12}};

        System.out.println("Matrix length " + matrix.length);

        // Loop through all rows
        for (int i = 0; i < matrix.length; i++) {
            // Loop through all elements of current row
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // ALSO POSSIBLE
//        for (int[] row: matrix)
//            System.out.println(Arrays.toString(row));
    }

    // Function to print Matrix
    static void printMatrix(int M[][],
                            int rowSize,
                            int colSize)
    {
        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < colSize; j++)
                System.out.print(M[i][j] + " ");

            System.out.println();
        }
    }

    // Function to multiply
    // two matrices A[][] and B[][]
    static void multiplyMatrix(
            int row1, int col1, int A[][],
            int row2, int col2, int B[][])
    {
        int i, j, k;

        // Print the matrices A and B
        System.out.println("\nMatrix A:");
        printMatrix(A, row1, col1);
        System.out.println("\nMatrix B:");
        printMatrix(B, row2, col2);

        // Check if multiplication is Possible
        if (row2 != col1) {

            System.out.println(
                    "\nMultiplication Not Possible");
            return;
        }

        // Matrix to store the result
        // The product matrix will
        // be of size row1 x col2
        int C[][] = new int[row1][col2];

        // Multiply the two marices
        for (i = 0; i < row1; i++) {
            for (j = 0; j < col2; j++) {
                for (k = 0; k < row2; k++)
                    C[i][j] += A[i][k] * B[k][j];
            }
        }

        // Print the result
        System.out.println("\nResultant Matrix:");
        printMatrix(C, row1, col2);
    }

//    Given the array nums consisting of 2n elements in the form [x1,x2,...,xn,y1,y2,...,yn].//
//    Return the array in the form [x1,y1,x2,y2,...,xn,yn].
//    Input: nums = [2,5,1,3,4,7], n = 3
//    Output: [2,3,5,4,1,7]
//    Explanation: Since x1=2, x2=5, x3=1, y1=3, y2=4, y3=7 then the answer is [2,3,5,4,1,7].
    private static int[] shuffleArray() {

        int nums[] = {1,2,3,4,4,3,2,1};
        int n = 4;

        int res[] = new int[nums.length];
        int index = 0;

        // O(n) and O(n)
        for (int i = 0, j = n; j < nums.length; i++, j++) {
            res[index] = nums[i];
            index++;
            res[index] = nums[j];
            index++;
        }


        // -------------------------------------------------------

        // Time O(n2) but space O(1)
        // each time we will set two elements from the
        // start to the valid position by swapping

        int currIdx = (nums.length - 1) / 2;

        while (currIdx > 0) {
            int count = currIdx, swapIdx = currIdx;

            // -- > means (-- && >) First compares and then decrements
            while (count-- > 0) {
                int temp = nums[swapIdx + 1];
                nums[swapIdx + 1] = nums[swapIdx];
                nums[swapIdx] = temp;
                swapIdx++;
            }
            currIdx--;
        }

        return res;
    }

    private static int[] runningSum() {

        int nums[] = {1,2,3,4,5};
        int arr[] = new int[nums.length];
        arr[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            arr[i] = arr[i-1] + nums[i];            // 1 3 6 10 15
        }

        // nums[i] += nums[i-1];    // 1 3 6 10 15

        return arr;
    }

    private static boolean isNumberPowerOf2(int numb) {

        // Naive method is to multiply till it is > 0

        boolean isPowerOf2 = false;

        while (numb > 1) {

            if(numb == 2) {
                isPowerOf2 = true;
                break;
            }

            if ((numb % 2) != 0) {
                isPowerOf2 = false;
                break;
            }

            numb = numb/2;
        }
        return isPowerOf2;

        //Another way of doing
        // Take the log of the number on base 2 and if you get an integer then the number is the power of 2
//        if(n==0)
//            return false;
//
//        return (int)(Math.ceil((Math.log(n) / Math.log(2)))) ==
//                (int)(Math.floor(((Math.log(n) / Math.log(2)))));
    }

    private static int findIndexOf1InInfinite0s1s() {

        int arr[] = {0,0,0,0,0,0,0,1,1,1,1,1,1,1,1}; // Must be sorted
        int lower = 0, upper = 1;

        while (arr[upper] == 0) {
            lower = upper;

            upper = 2 * upper;
        }

        return indexOf1(arr, lower, upper);
    }

    private static int indexOf1(int arr[], int left, int right){

        int mid = 0;

        while (left <= right) {

            mid = left + (right - left)/2;

            if (arr[mid] == 1 && (mid == 0 || arr[mid-1] == 0))
                break;

            else if (arr[mid] == 1)
                right = right - 1;

            else
                left = left + 1;
        }

        return mid;
    }

    private static void sortArrayUsingPriorityQueue() {
        int arr[] = {4,1,3,6,2,5};

        Queue<Integer> q = new PriorityQueue<>((a,b) -> (a - b));
        for (int i : arr) {
            q.offer(i);
        }

        for (int i = 0; !q.isEmpty(); i++) {
            arr[i] = q.poll();
        }

        System.out.println("Array sort " + Arrays.toString(arr));
    }

    private static void sort0sAnd1s(int arr[]) {
        //1,1,0,1,0,0,0,1,0
        int left = 0, right = arr.length - 1;

        while (left < right) {

            if (arr[left] == 0) {
                left++;
            } else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                right--;
            }
        }
    }

    private static void sort0s1s2sDutchFlagNationalProblem(int arr[]) {

        int low = 0, high = arr.length - 1;
        int mid = 0 ;

        while (mid <= high) {
            switch (arr[mid]) {

                case 0 : int temp = arr[low];
                         arr[low] = arr[mid];
                         arr[mid] = temp;

                         low++;
                         mid++;
                         break;

                case 1:  mid++;
                         break;

                case 2 : int temp1 = arr[mid];
                         arr[mid] = arr[high];
                         arr[high] = temp1;

                         high--;
                         break;

                default:break;
            }
        }
    }

    private static void pushZerosToEnd(int arr[]) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }

        while (count < arr.length) {
            arr[count++] = 0;
        }
    }

    // Finding smallest positive number ( > 0) which does not occur in the given array
    // {1,3,6,2,4,7} ==> must return 5
    // {1,2,3} => must return 4
    // {-1,-2} ==> must return 1
    // {2} ==> must return 1
    private static int findSmallestPositiveNumberNotOccurringInInoutArray(int arr[]) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 1; i <= arr.length; i++) {
            map.put(i, 0);
        }

        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            }
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 0) {
                return entry.getKey();
            }
        }

        return arr.length + 1;
    }

    private static void findPivotWhenLeftElementsEqualsRightElements() {

        // Here left of 3rd index(7) and right of 3rd index equals 13
        int arr[] = {1,8,4,7,6,7};
        int totalSum = 0;
        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }

        for (int i = 0; i < arr.length; i++) {

            if (leftSum == totalSum - leftSum - arr[i]) {
                System.out.println("Pivot index where left elements equals right elements " + i);
                break;
            }
            leftSum += arr[i];
        }
    }

    private static void find2LargestNumbersInUnsortedArray() {
        int arr[] = {9, 4, 8, 7, 13, 13, 10, 6};

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > max1) {
                max2 = max1;  // MIN 4 8 9 10
                max1 = arr[i];  // 9 10 13
            } else if (arr[i] > max2 &&
                        arr[i] != max1) {       // If there are repeated numbers
                max2 = arr[i];
            }
        }

        System.out.println("2 largest numbers are " + max1 + " " + max2);
    }

    private static int[] squareOfPositiveAndNegativeElements(int arr[]) {

        if (arr == null)
            return null;
        // -5 -2 1 4 9

        int res[] = new int[arr.length];
        int negativeLength = 0, positiveLength = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < 0) {
                negativeLength++;
            }

            if (arr[i] >= 0) {
                positiveLength++;
            }
        }

        int negArr[] = new int[negativeLength];
        int posArr[] = new int[positiveLength];

        int k = 0, m = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                negArr[k++] = arr[i];
            }

            if (arr[i] >= 0) {
                posArr[m++] = arr[i];
            }
        }

        // -5 -2
        // 1 4 9

        // 25 4
        for (int i = 0 ; i < negativeLength; i++) {
            negArr[i] = negArr[i] * negArr[i];
        }

        // 1 16 81
        for (int i = 0; i < positiveLength; i++) {
            posArr[i] = posArr[i] * posArr[i];
        }

        int z = 0;
        int s = negativeLength - 1, t = 0;

        // 25 4
        // 1 16 81

        // 1 4 16 25 81
        while (s >= 0 && t < positiveLength) {
            if (negArr[s] < posArr[t]) {
                res[z++] = negArr[s--];
            }
            else {
                res[z++] = posArr[t++];
            }
        }

        while (s >= 0) {
            res[z++] = negArr[s--];
        }

        while (t < positiveLength) {
            res[z++] = posArr[t++];
        }

        return res;
    }

//    Input: nums = [8,1,2,2,3]
//    Output: [4,0,1,1,3]
//    Explanation:
//    For nums[0]=8 there exist four smaller numbers than it (1, 2, 2 and 3).
//    For nums[1]=1 does not exist any smaller number than it.
//    For nums[2]=2 there exist one smaller number than it (1).
//    For nums[3]=2 there exist one smaller number than it (1).
//    For nums[4]=3 there exist three smaller numbers than it (1, 2 and 2).

    public int[] smallerNumbersThanCurrent(int[] nums) {

        if (nums == null)
            return null;

        int max = Integer.MIN_VALUE;
        int out[] = new int[nums.length];

        for (int i = 0 ; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }

        int res[] = new int[max + 1];

        for (int i = 0; i < nums.length; i++) {
            res[nums[i]]++; // 0 1 2 1 0 0 0 0 1 0
        }

        for (int i = 1; i < res.length; i++) {
            res[i] = res[i-1] + res[i]; // 0 1 3 4 4 4 4 4 5 5
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                out[i] = 0;             // Assuming positive integers
            } else {
                out[i] = res[nums[i] - 1];      //  4 0 1 1 3
            }
        }

        return out;
    }

    //Input : arr[] = { 1, 1, 2, 2, 3, 3, 4, 5}
    //            k = 3
    //Output : 5 7
    //
    //Input : arr[] = { 1, 2, 2, 3}
    //            k = 2
    //Output : 0 1

    private static int[] nonRepeatingSmallestSubArray(int[] arr, int k) {
        List<Integer> list = new ArrayList<>();

        int first = 0, second = 0, elem = 0;
        for (int i = 1; i < arr.length; i++) {
            first = elem;
            if (arr[i] != arr[i-1]) {
                second = i;
            } else {
                if ((second - first) + 1 == k) {    // Inclusive of both second and first
                    break;
                }
                elem = i;
                second = 0;
            }
        }

        list.add(first);
        list.add(second);

        int res[] = new int[list.size()];

        for (int i = 0; i < res.length; i++) {
            res[i] = list.get(i);
        }

        return res;
    }

    public int maximum69Number (int num) {
        boolean wasDigitChanged = false;
        int result = 0;
        int reversed = 0;

        while (num > 0) {  // Reverse the number
            reversed = (reversed * 10) + num % 10;
            num /= 10;
        }

        while (reversed > 0) { // Reverse it back to the original order
            int digit = reversed % 10;

            if (!wasDigitChanged && digit == 6) { // But first, replace the first 6 encountered with a 9
                digit = 9;
                wasDigitChanged = true;
            }

            result = (result * 10) + digit;
            reversed /= 10;
        }
        return result;

        // TODO Using string, this is also well accepted
        // Runtime: 0 ms, faster than 100.00% of Java online submissions for Maximum 69 Number.
        // Memory Usage: 35.6 MB, less than 93.04% of Java online submissions for Maximum 69 Number.
//        int max = num;
//        String str = String.valueOf(num);
//        char charArr[] = str.toCharArray();
//
//        for (int i = 0; i < charArr.length; i++) {
//            char temp = charArr[i];
//
//            if (charArr[i] == '6') {
//                charArr[i] = '9';
//            }
//
//            String val = new String(charArr);
//            int tempMax = Integer.parseInt(val);
//
//            if (tempMax > max) {
//                max = tempMax;
//            }
//
//            if (temp == '6')
//                charArr[i] = temp;
//        }
//
//        return max;
    }

    // Given arr1[] = {1,3,5,7} and arr2[] = {2,4,6,8};
    // Output = {1,2,3,4,5,6,7,8}
    private static void merge2SortedArraysInLinearSpace(){

        int arr1[] = {1,3,5,7};
        int arr2[] = {2,4,6,8};
        int res[] = new int[arr1.length + arr2.length];

        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j])
                res[k++] = arr1[i++];
            else
                res[k++] = arr2[j++];
        }

        while (i < arr1.length) {
            res[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            res[k++] = arr2[j++];
        }

        System.out.println("Merge 2 arrays in linear space " + Arrays.toString(res));
    }

    //Input: ar1[] = {1, 5, 9, 10, 15, 20};
    //       ar2[] = {2, 3, 8, 13};
    //Output: ar1[] = {1, 2, 3, 5, 8, 9}
    //        ar2[] = {10, 13, 15, 20}

    // Really easy if you focus
    private static void merge2SortedArraysInConstantSpace() {

        int arr1[] = {1,3,5,7};
        int arr2[] = {2,4,6,8};


        int m = arr1.length;
        int n = arr2.length;

        // Consider each element `arr1[i]` of array `arr1` and ignore the element if it is
        // already in the correct order; otherwise, swap it with the next smaller
        // element, which happens to be the first element of `arr2`.
        for (int i = 0; i < m; i++)
        {
            // compare the current element of `X[]` with the first element of `Y[]`
            if (arr1[i] > arr2[0])
            {
                // swap `X[i] with `Y[0]`
                int temp = arr1[i];
                arr1[i] = arr2[0];
                arr2[0] = temp;

                int first = arr2[0];

                // move `Y[0]` to its correct position to maintain the sorted
                // order of `Y[]`. Note: `Y[1…n-1]` is already sorted
                int k;
                for (k = 1; k < n && arr2[k] < first; k++) {
                    arr2[k - 1] = arr2[k];
                }

                arr2[k - 1] = first;
            }
        }

        System.out.println("Merge 2 arrays in constant space arr1 " + Arrays.toString(arr1));
        System.out.println("Merge 2 arrays in constant space arr2 " + Arrays.toString(arr2));
    }

    // Minimum time required to produce m items
    // Input : arr[] = {1, 2, 3}, m = 11
    // Output : 6
    // In 6 sec, machine 1 produces 6 items, machine 2 produces 3 items,
    // and machine 3 produces 2 items. So to produce 11 items minimum
    // 6 sec are required.

    // Return the minimum time required to
    // produce m items with given machines.
    static int minTime(int []arr, int n,
                       int m)
    {

        // Initialise time, items equal to 0.
        int t = 0;

        while (true)
        {
            int items = 0;

            // Calculating items at each second
            for (int i = 0; i < n; i++)
                items += (t / arr[i]);

            // If items equal to m return time.
            if (items >= m)
                return t;

            t++; // Increment time
        }
    }

    // Buy and sell stock
    // You are given an array prices where prices[i] is the price of a given stock on the ith day.
    //
    // You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
    //
    // Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
    // {7,5,1,2,3,6,4}
    private static int maxProfit(int[] prices) {
        int maxPrice = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i<prices.length;i++){
            if(prices[i]<minPrice){
                minPrice = prices[i];
            }
            if(prices[i]-minPrice>maxPrice){
                maxPrice = prices[i]-minPrice;
            }
        }
        return maxPrice;
    }

    // Best time to buy and sell stock
    // You are given an array prices where prices[i] is the price of a given stock on the ith day.
    //
    // Find the maximum profit you can achieve. You may complete as many transactions as you like (i.e., buy one and sell one share of the stock multiple times).
    //
    // Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).
    private static int maxProfitInManyTransactions(int[] prices) {

        if (prices == null)
            return 0;

        int max=0;
        for(int i=1 ; i<prices.length ; i++)
        {
            if(prices[i]>prices[i-1])
            {
                max+=prices[i]-prices[i-1];
            }
        }
        return max;
    }

    // https://www.geeksforgeeks.org/number-subarrays-m-odd-numbers/
    // Below problem is to find sub arrays with k or less odd numbers
    // GeeksforGeeks problem was to find subarrays with exactly k odd numbers
    private static int subArraysWithKOddNumbers(int arr[], int k) {
        int globalCount = 0;

//        1,2,3,4 => k = 2
//        {1}, {3}, {1,2}, {2,3}, {3,4}, {1,2,3}, {2,3,4}, {1,2,3,4}
//        i = 0; globalCount = 2 ({1} {3})
//        i = 1; globalCount = 1 ({3})
//        i = 2; globalCount = 1 ({3})

        // 1 2 3 4, k = 2
        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = i; j < arr.length; j++) {
               // boolean flag = false;
                if (arr[j] % 2 == 1) {
                    count++;
                   // flag = true;
                }

                if (count !=0 && count <= k) {
                    globalCount++;
                }
            }
        }

//        int count = 0;
//        int prefix[] = new int[arr.length + 1];
//        int odd = 0;
//
//        // Traverse in the array
//        for (int i = 0; i < arr.length; i++)
//        {
//            prefix[odd]++;
//
//            // If array element is odd
//            if ((arr[i] & 1) == 1)
//                odd++;
//
//            // When number of odd
//            // elements >= M
//            if (odd >= k)
//                count += prefix[odd - k];
//        }
//        globalCount = count;
//
//        return count;

//        prefix[0] = 1; odd = 1; count = 0
//        prefix[1] = 1; odd = 1; count = 0
//        prefix[1] = 2; odd = 2; count = 1
//        prefix[2] = 3; odd = 2; count = 2

        return globalCount;
    }

    private static int marsExploration(String s) {
        // Write your code here
        int count = 0;

        for (int i = 0, j = i + 3; i < s.length(); i = i + 3, j = j + 3) {
            // SOSSPSSQSSOR
            // 1. SOS i = 0, j = 3
            // 2. SPS i = 3, j = 6
            // 3. SQS i = 6, j = 9
            // 4. SOR i = 9, j = 12
            String SOS = s.substring(i, j);
            if (!SOS.equals("SOS")) {
                count++;
            }
        }

        return count;
    }


    // 1. Traverse the array from start to end.
    // 2. For every element, traverse the array from start to that index and find the maximum height (a) and
    //    traverse the array from the current index to end and find the maximum height (b).
    // 3. The amount of water that will be stored in this column is min(a,b) – array[i], add this value to total amount of water stored
    // 4. Print the total amount of water stored.
    private static int trapRainWater(int[] height) {

        int amountTrapped = 0;

        // O(n2) and O(1)

//        for (int i = 1; i < height.length - 1; i++) {
//
//            int leftMaxHeight = height[i];
//
//            for (int j = 0; j < i; j++) {
//                leftMaxHeight = Math.max(leftMaxHeight, height[j]);
//            }
//
//            int rightMaxHeight = height[i];
//
//            for (int k = i + 1; k < height.length; k++) {
//                rightMaxHeight = Math.max(rightMaxHeight, height[k]);
//            }
//
//            int minHeight = Math.min(leftMaxHeight, rightMaxHeight);
//
//            amountTrapped += minHeight - height[i]; // 0 3 1 3 0
//        }


        // O(n) and O(n)
        int n = height.length;
        int left[] = new int[n], right[] = new int[n];

        left[0] = height[0];

        for (int i = 1; i < n; i++) {       // 3 0 2 0 4 ==> 3 3 3 3 4
            left[i] = Math.max(left[i-1], height[i]);
        }

        right[n - 1] = height[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i+1], height[i]);  // 3 0 2 0 4 => 4 4 4 4 4
        }

        for (int i = 1; i < n - 1; i++) {
            amountTrapped += Math.min(left[i], right[i]) - height[i];  // 0 3 1 3 0
        }

        return amountTrapped;
    }

    //Problem 1
    //
    //You have a stream of numbers : 5,2,8,3,4,9,10,2....
    //
    //
    //Rest,HTTP,SOcket
    //
    //You need to find the median of these numbers
    //
    //Median
    //
    //1)Odd : It will be the middle element
    //2)Even : Its the average of 2 middle elements
    //
    //
    //Contraint
    //
    //1)You cannot sort the list (Collection.sort() -- cannot use)
    //
    //  O(n^2logn)
    //
    //Acheive : O(nlogn)
    //
    //
    //2)You can use an auxilalary space of size :n
    //
    //
    //while(true)
    //{
    //  data = stream.read();
    //
    //  if(data!=null)
    //  {
    //    calculateMedian(data);
    //  }
    //
    //}
    //
    //
    //Input : 5,2,8,3,4,9,10,2....
    //
    //Output
    //
    //5 3.5 5 2.5 4......
    private static void findMedian() {
        int stream[] = {5,2,8,3,4,9,10,2};
        Queue<Integer> maxPQ = new PriorityQueue<>((a,b) -> (a - b));
        Queue<Integer> minPQ = new PriorityQueue<>((a,b) -> (a - b));
        double median = 0.0d;


        // maxPQ = 5 8 9 10
        // minPQ = 2 2 3 4
        // median = 5 3.5 5 3.5 4 3.5 5 3.5
        for (int i = 0; i < stream.length; i++) {

            maxPQ.offer(stream[i]);

            if (maxPQ.size() > minPQ.size() + 1) {
                minPQ.offer(maxPQ.poll());
                median = (double) (maxPQ.peek() + minPQ.peek())/2;
            }
            else {
                median = maxPQ.peek();
            }
            System.out.print(median + " ");
        }
    }

    private static boolean checkMatchingWordInMCrossNMatrix(char[][] charArray, int rows, int columns, String word) {

        int wordLength = word.length();

        if (wordLength > rows * columns)
            return false;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                if (charArray[i][j] == word.charAt(0)) {

                    if (findMatch(charArray, word, i, j, rows, columns, 0))
                        return true;

                }
            }
        }
        return false;
    }

    private static boolean findMatch(char[][] charArray, String word, int x, int y,
                                        int nrow, int ncol, int level) {

        int wordLength = word.length();

        if (level == wordLength) {
            return true;
        }

        if (x < 0 || y < 0 || x >=nrow || y >= ncol) {
            return false;
        }

        if (charArray[x][y] == word.charAt(level)) {

            char temp = charArray[x][y];
            charArray[x][y] = '#';

            boolean result = findMatch(charArray, word, x + 1, y, nrow, ncol, level + 1) ||
                             findMatch(charArray, word, x - 1, y, nrow, ncol, level + 1) ||
                             findMatch(charArray, word, x, y + 1, nrow, ncol, level + 1) ||
                             findMatch(charArray, word, x, y - 1, nrow, ncol, level + 1);

            charArray[x][y] = temp;
            return result;
        }
        return false;
    }

    static class PlayerToReachDestination {

        //N x N 2D map
        //true = clear path, false = wall
        //
        //The player can move in 4 directions (up, down, left, right), but cannot pass through the wall. Find the minimum number of steps from (0, 0) to (N - 1, N - 1).
        //
        //Example:
        //T
        //-> 0
        //
        //T T
        //F T
        //-> 2
        //
        //T F T T T
        //T F T F T
        //T F T F T
        //T F T F T
        //T T T F T
        //->16
        //
        //T T T T T
        //T F T F T
        //T F T F T
        //T F T F T
        //T T T F T
        //->8

//        static int SIZE = 5;
//
////        static boolean arr[][] = {  {true, true, false, true},
////                                    {true, true, true, true},
////                                    {true, true, true, true},
////                                    {true, true, false, true}};
////
////        static boolean arr[][] = {  {true, true},
////                                    {false, true}};
//
        static boolean arr[][] = {  {true, false, true, true, true},
                                    {true, false, true, false, true},
                                    {true, false, true, false, true},
                                    {true, false, true, false, true},
                                    {true, true, true, false, true}};

        static int grid[][] = { {0,1,0,0,0},
                                {0,1,0,1,0},
                                {0,1,0,1,0},
                                {0,1,0,1,0},
                                {0,0,0,1,0}};

        static int grid1[][] = {    {0,0,0,0,0},
                                    {0,1,0,1,0},
                                    {0,1,0,1,0},
                                    {0,1,0,1,0},
                                    {0,0,0,1,0}};
//
////        static boolean arr[][] = {  {true, false, true, true},
////                                    {true, false, true, false},
////                                    {true, false, true, false},
////                                    {true, false, true, true}};
//
//
//        // I assume your board is always square because of new char[SIZE][SIZE]
//        private static boolean isOutOfBounds(int coord) {
//            return coord < 0 || coord >= SIZE;
//        }
//
//        /**
//         * Checks, if the given coordinate is inside bounds and is not a wall.
//         */
//        private static boolean isValid(int x, int y) {
//            return !isOutOfBounds(x) &&
//                    !isOutOfBounds(y) &&
//                    arr[x][y];
//        }
//
//        // I assume you have directions "u", "r", "d", "l"
//        private static boolean canGoDirection(String direction, int currX, int currY) {
//            switch (direction) {
//                case "u":
//                    return isValid(currX, currY - 1);
//                case "r":
//                    return isValid(currX + 1, currY);
//                case "d":
//                    return isValid(currX, currY + 1);
//                case "l":
//                    return isValid(currX - 1, currY);
//                default:
//                    throw new IllegalArgumentException(direction + " is not a valid direction.");
//            }
//        }

        public static void main(String[] args) {

            int steps;

            steps = shortestPathBinaryMatrix(grid1);
            System.out.println("Steps " + steps);
        }

        private static final int[][] directions =
                new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};

        private static int shortestPathBinaryMatrix(int[][] grid) {

            // Firstly, we need to check that the start and target cells are open.
            if (grid[0][0] != 0 || grid[grid.length - 1][grid[0].length - 1] != 0) {
                return -1;
            }

            // Set up the BFS.
            Queue<int[]> queue = new ArrayDeque<>();
            grid[0][0] = 1;
            queue.add(new int[]{0, 0});

            // Carry out the BFS
            while (!queue.isEmpty()) {
                int[] cell = queue.remove();
                int row = cell[0];
                int col = cell[1];
                int distance = grid[row][col];
                if (row == grid.length - 1 && col == grid[0].length - 1) {
                    return distance;
                }
                for (int[] neighbour : getNeighbours(row, col, grid)) {
                    int neighbourRow = neighbour[0];
                    int neighbourCol = neighbour[1];
                    queue.add(new int[]{neighbourRow, neighbourCol});
                    grid[neighbourRow][neighbourCol] = distance + 1;
                }
            }

            // The target was unreachable.
            return -1;
        }

        private static List<int[]> getNeighbours(int row, int col, int[][] grid) {
            List<int[]> neighbours = new ArrayList<>();
            for (int i = 0; i < directions.length; i++) {
                int newRow = row + directions[i][0];
                int newCol = col + directions[i][1];
                if (newRow < 0 || newCol < 0 || newRow >= grid.length
                        || newCol >= grid[0].length
                        || grid[newRow][newCol] != 0) {
                    continue;
                }
                neighbours.add(new int[]{newRow, newCol});
            }
            return neighbours;
        }

         // Working condition - not tested
//        private class Point{
//            private int x;
//            private int y;
//            public Point(int x, int y){
//                this.x = x;
//                this.y = y;
//            }
//        }
//        public int shortestPathBinaryMatrix(int[][] grid) {
//            int n = grid.length -1;
//            if(grid[0][0] ==1 || grid[n][n] ==1){
//                return -1;
//            }
//            int level = 0;
//            Queue<Point> qu =new LinkedList<>();
//            qu.offer(new Point(0,0));
//            while(!qu.isEmpty()){
//                int size= qu.size();
//                while(size-->0){
//                    Point head = qu.poll();
//                    int x = head.x;
//                    int y = head.y;
//
//                    if(x == n && y ==n ){
//                        return level+1;
//                    }
//
//                    if(x < 0 || y<0 || x>n || y >n || grid[x][y] >=1){
//                        continue;
//                    }
//
//                    grid[x][y] = 2;
//                    qu.offer(new Point(x-1, y));
//                    qu.offer(new Point(x+1, y));
//                    qu.offer(new Point(x, y-1));
//                    qu.offer(new Point(x, y+1));
//
//
//                    qu.offer(new Point(x-1, y-1));
//                    qu.offer(new Point(x-1, y+1));
//                    qu.offer(new Point(x+1, y-1));
//                    qu.offer(new Point(x+1, y+1));
//
//                }
//                level++;
//            }
//            return -1;
//        }
    }
}
