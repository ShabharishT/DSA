import java.util.*;

public class SortingExamples {

    // Driver method
    public static void main(String args[]) {
        int arr[] = {12, 11, 13, 5, 6, 7};

        System.out.println("Given Array");
        MergeSort mergeSort = new MergeSort();
        mergeSort.printArray(arr);

        MergeSort ms = new MergeSort();
        ms.sort(arr, 0, arr.length - 1);

        System.out.println("\nMerge Sorted array");
        mergeSort.printArray(arr);

        int arr1[] = {10, 7, 8, 9, 1, 5};
        int n = arr.length;

        QuickSort qs = new QuickSort();
        qs.sort(arr1, 0, n-1);

        System.out.println("Quick sorted array");
        qs.printArray(arr1);

        System.out.println("Counting sorted array");

        CountingSort cs = new CountingSort();
        System.out.println(Arrays.toString(cs.sort(new int[]{1, 4, 1, 2, 7, 5, 2})));

        TopologicalSort topologicalSort = new TopologicalSort();
        TopologicalSort.Graph g = topologicalSort.new Graph(6);
        g.addEdge(5, 2);
        g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(4, 1);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        g.TopologicalSort();

        Integer intarr[] = {2,12,5,1,321,121};
        Arrays.sort(intarr, Collections.reverseOrder());
        System.out.println(Arrays.toString(intarr));
    }


    /* Java program for Merge Sort */
    static class MergeSort {
        // Merges two subarrays of arr[].
        // First subarray is arr[l..m]
        // Second subarray is arr[m+1..r]
        void merge(int arr[], int left, int mid, int right) {
            // Find sizes of two subarrays to be merged
            int n1 = mid - left + 1;
            int n2 = right - mid;

            /* Create temp arrays */
            int L[] = new int[n1];
            int R[] = new int[n2];

            /*Copy val to temp arrays*/
            for (int i = 0; i < n1; ++i)
                L[i] = arr[left + i];
            for (int j = 0; j < n2; ++j)
                R[j] = arr[mid + 1 + j];

            /* Merge the temp arrays */

            // Initial indexes of first and second subarrays
            int i = 0, j = 0;

            // Initial index of merged sub array
            int k = left;

            while (i < n1 && j < n2) {
                if (L[i] <= R[j]) {
                    arr[k] = L[i];
                    i++;
                } else {
                    arr[k] = R[j];
                    j++;
                }
                k++;
            }

            /* Copy remaining elements of L[] if any */
            while (i < n1) {
                arr[k] = L[i];
                i++;
                k++;
            }

            /* Copy remaining elements of R[] if any */
            while (j < n2) {
                arr[k] = R[j];
                j++;
                k++;
            }
        }

        // Main function that sorts arr[l..r] using
        // merge()
        void sort(int arr[], int left, int right) {
            if (left < right) {
                // Find the middle point
                int mid = (left + right) / 2;

                // Sort first and second halves
                sort(arr, left, mid);
                sort(arr, mid + 1, right);

                // Merge the sorted halves
                merge(arr, left, mid, right);
            }
        }

        /* A utility function to print array of size n */
        void printArray(int arr[]) {
            int n = arr.length;
            for (int i = 0; i < n; ++i)
                System.out.print(arr[i] + " ");
            System.out.println();
        }

    }



    // Java program for implementation of QuickSort
    static class QuickSort {
        /* This function takes last element as pivot,
           places the pivot element at its correct
           position in sorted array, and places all
           smaller (smaller than pivot) to left of
           pivot and all greater elements to right
           of pivot */
        int partition(int arr[], int low, int high) {
            int pivot = arr[high];  // 10, 1, 8, 9, 7, 5
            int i = (low - 1); // index of smaller element
            for (int j = low; j < high; j++) {
                // If current element is smaller than or
                // equal to pivot
                if (arr[j] <= pivot) {
                    i++;

                    // swap arr[i] and arr[j]
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            // swap arr[i+1] and arr[high] (or pivot)
            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;

            return i + 1;
        }


        /* The main function that implements QuickSort()
          arr[] --> Array to be sorted,
          low  --> Starting index,
          high  --> Ending index */
        void sort(int arr[], int low, int high) {
            if (low < high) {
            /* pi is partitioning index, arr[pi] is
              now at right place */
                int pi = partition(arr, low, high);

                // Recursively sort elements before
                // partition and after partition
                sort(arr, low, pi - 1);
                sort(arr, pi + 1, high);
            }
        }

        /* A utility function to print array of size n */
        void printArray(int arr[]) {
            int n = arr.length;
            for (int i = 0; i < n; ++i)
                System.out.print(arr[i] + " ");
            System.out.println();
        }
    }

    // -------------------------------------

    // First element as pivot

    private void quickSort(int[] arr, int left, int right) {

        if (left < right) {
            int pivot = partitionQS(arr, left, right);
            quickSort(arr, left, pivot - 1);
            quickSort(arr, pivot + 1, right);
        }
    }

    private int partitionQS(int arr[], int low, int high) {
        int left = low, right = high, pivot = arr[low];

        while (left < right) {

            while ((left < arr.length) && arr[left] <= pivot ) {
                left++;
            }
            while ((right > 0) && arr[right] > pivot) {
                right--;
            }

            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
            }
        }

        arr[low] = arr[right];
        arr[right] = pivot;

        return right;
    }

    //Counting sort is a sorting technique based on keys between a specific range.
    //It works by counting the number of objects having distinct key values (kind of hashing).
    //Time Complexity: O(n+k) where n is the number of elements in input array and k is the range of input.
    //Auxiliary Space: O(n+k)

    static class CountingSort {
        /*
         *    For simplicity, consider the val in the range 0 to 9.
              Input val: 1, 4, 1, 2, 7, 5, 2
              1) Take a count array to store the count of each unique object.
              Index:     0  1  2  3  4  5  6  7  8  9
              Count:     0  2  2  0   1  1  0  1  0  0

              2) Modify the count array such that each element at each index
              stores the sum of previous counts.
              Index:     0  1  2  3  4  5  6  7  8  9
              Count:     0  2  4  4  5  6  6  7  7  7

              The modified count array indicates the position of each object in
              the output sequence.

              3) Output each object from the input sequence followed by
              decreasing its count by 1.
              Process the input val: 1, 4, 1, 2, 7, 5, 2. Position of 1 is 2.
              Put val 1 at index 2 in output. Decrease count by 1 to place
              next val 1 at an index 1 smaller than this index.
         */

        int[] sort(int arr[]) {

            //For simplicity, considering from 0 to 9
            int count[] = new int[9];
            int out[] = new int[arr.length];

            for (int i = 0; i < count.length; i++) {
                count[i] = 0;
            }

            for (int i = 0; i < arr.length; i++) {
                count[arr[i]]++;
            }

            for (int i = 1; i < count.length; i++ ) {
                count[i] = count[i-1] + count[i];
            }

            for (int i = 0; i <arr.length; i++) {
                int temp = count[arr[i]] - 1;
                out[temp] = arr[i];
                count[arr[i]]--;
            }

            return out;
        }
    }

    // Topological sorting for Directed Acyclic Graph (DAG) is a linear ordering of vertices such that for every directed edge u v,
    // vertex u comes before v in the ordering. Topological Sorting for a graph is not possible if the graph is not a DAG.

    // A directed acyclic graph is a directed graph that has no cycles.

    // The first vertex in topological sorting is always a vertex with in-degree as 0 (a vertex with no incoming edges).

    // In DFS, we print a vertex and then recursively call DFS for its adjacent vertices.
    // In topological sorting, we need to print a vertex before its adjacent vertices.
    static class TopologicalSort {

         class Graph {

             int V;
             List<Integer> adj[];

             Graph(int v) {
                 V = v;
                 adj = new LinkedList[V];
                 for (int i = 0; i < V; i++) {
                     adj[i] = new LinkedList();
                 }
             }

             void addEdge(int v, int w) {
                 adj[v].add(w);
             }

             void TopologicalSort () {

                 boolean visited[] = new boolean[V];

                 Stack<Integer> stack = new Stack<>();

                 for (int i = 0; i < V; i++) {
                     if (!visited[i]) {
                         TopologicalSortUtil(i, visited, stack);
                     }
                 }

                 System.out.println("Topological Sorting ");
                 while (!stack.isEmpty()) {
                     System.out.print(stack.pop() + " ");
                 }

                 System.out.println();
             }

             void TopologicalSortUtil (int s, boolean visited[], Stack<Integer> stack) {

                 visited[s] = true;

                 Iterator<Integer> it = adj[s].listIterator();

                 while (it.hasNext()) {

                     int n = it.next();

                     if (!visited[n]) {
                         TopologicalSortUtil(n, visited, stack);
                     }
                 }

                 stack.push(s);
             }
         }
    }
}
