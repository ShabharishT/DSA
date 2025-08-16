import java.util.ArrayList;
import java.util.List;

public class ListIntegerPermutations {

    private static int count = 0;

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        List<List<Integer>> res = new ArrayList<>();
        arrayPermutation(list, res, 0);

        int count = 0;
        for (List<Integer> list1: res) {
            System.out.print("List " + ++count + " ");
            for (Integer inte : list1) {
                System.out.print(inte + " ");
            }
            System.out.println();
        }
    }

    private static void arrayPermutation (List<Integer> list, List<List<Integer>> res, int k) {

        if (k == list.size())
        {
            List<Integer> localList = new ArrayList<>();
            for (int i = 0; i < list.size(); i++)
            {
                System.out.print(" [" + list.get(i) + "] ");
                localList.add(list.get(i));
            }
            System.out.println(count++);
            res.add(localList);
        }
        else {

            for (int i = k; i < list.size(); i++) {
                int temp = list.get(i);
                list.set(i, list.get(k));
                list.set(k, temp);

                arrayPermutation(list, res, k + 1);

                temp = list.get(i);
                list.set(i, list.get(k));
                list.set(k, temp);
            }
        }
    }
}
