/**
 * Created by shabt on 11/10/16.
 */
public class Enums {

    private enum testEnum {
        SH(3), AB(1), HA(2), RI(0);

        public final int n;
        testEnum(int num){
            this.n = num;
        }
    }

    public static void main (String args[]){
        testEnum arr[] = testEnum.values();

        for(testEnum a:arr)
            System.out.println(a);

        int vl = testEnum.AB.ordinal();

        System.out.println(vl);

        System.out.println("name " + testEnum.AB.name());
    }
}
