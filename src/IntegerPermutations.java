public class IntegerPermutations {

    static int count = 1;
    public static void main(String[] args) {
        //func1(3, 1, 5);
        int arr[] = {1,2,3};
        permute(arr, 0);
    }

    private static void func1(int d, int min, int max) {
        func1(d, min, max, "");
    }

    private static void func1(int d, int min, int max, String prefix) {
        if (d == 0) {
            System.out.println(prefix);
        } else {
            for (int i = min; i <= max; i++) {
                if (d == 1) {
                    func1(d - 1, min, max, prefix + i);
                } else {
                    func1(d - 1, min, max, prefix + i + ", ");
                }
            }
        }
    }

    private static void permute(int[] a, int k)
    {
        if (k == a.length)
        {
            for (int i = 0; i < a.length; i++)
            {
                System.out.print(" [" + a[i] + "] ");
            }
            System.out.println(count++);
        }
        else
        {
            for (int i = k; i < a.length; i++)
            {
                int temp = a[k];
                a[k] = a[i];
                a[i] = temp;

                permute(a, k + 1);

                temp = a[k];
                a[k] = a[i];
                a[i] = temp;
            }
        }
    }
}