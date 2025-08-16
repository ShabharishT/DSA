public class DynamicProgrammingExamples {

    static int tabulation(int n) {
        // Tabulated version to find factorial x.

        int dp[] = new int[n + 1];

        // base case
        dp[0] = 1;
        for (int i = 1; i <= n; i++)
        {
            dp[i] = dp[i-1] * i;
        }

        return dp[n];
    }

    // Memoized version to find factorial x.
    // To speed up we store the values
    // of calculated states
    int dpM[] = new int[Integer.MAX_VALUE];

    int memoization(int x) {

        if (x==0)
            return 1;

        if (dpM[x]!=-1)
            return dpM[x];

        return (dpM[x] = x * memoization(x-1));
    }

    public static void main(String[] args) {

        System.out.println(tabulation(4));
    }
}
