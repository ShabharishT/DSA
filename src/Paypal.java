

// input "DDUUUUDDDU"
// valleycount = 2

// -1 -1 +1 +1 +1 +1 -1 -1 -1 +1
// 2

// "DUDUDUDUDUDU"
// -1 1 -1 1 -1 +1 -1 +1 -1 +1
// 1 + 1 + 1 + 1 + 1

public class Paypal {

    public static void main(String[] args) {
        System.out.println("Valley count " + countValley("DUDUDUDUDUDU"));
    }

    static int countValley(String str) {

        if (str == null || str.equals(""))
            return 0;

        int countValley = 0;
        int total = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == 'D') {
                total--;

                if (total == -1) {
                    countValley++;
                }
            }
            else if (str.charAt(i) == 'U') {
                total++;
            }
        }
        return countValley;
    }


    // input1 = 5
    // input2 = {0,4}

    // modified input arr -1 1 2 3 -1

    // maxCount = 0

    // outer loop --> arr
    // leftSum, rightSum, count inside the loop

    // -1 count = 0

    // 1
    // distance from that city to left until I hit -1 -> leftSum = 1
    // distance from that city to right until I hit -1 -> rightSum = 3
    // Min(1, 3) => count = 1
    // count > maxCount
    // maxCount = 1

    // Time - Quadratic

    // leftArr

    // -1 1 2 3 -1

    // -1 1 2 1 -1

    // -1 0 2 5 4
    // -1 0 2 3 2

    // 0 0 2 2 2


    // 0 1 2 3 4 5 6 7
    // mid = 4
    // 3

    // 0 1 2 3 4 5 6 7 8 9 10 11

    // 10
    // 1

    // 0 - 10 ==> 5

    // 0 - 50
    // 21, 24
    // 1st city till 1st radio => 1stcount
    // Next city after 1st radio - till next radio station => 2n count
    // 2nd radio till last city => 3rd count

    // 3rd count
    // 25 - 50
    // 37
    // 50 - 37 => 13

    // maxDistance
    // 0th city to the 1st radio => distance = x/2;distance
    // 1st radio till next radio =>





}
