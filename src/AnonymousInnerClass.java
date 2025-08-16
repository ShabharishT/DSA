import java.util.Arrays;

abstract class Calculate
{
    abstract int multiply(int a, int b);
}

public class AnonymousInnerClass
{
    public static void main(String[] args)
    {
        int result = new Calculate()
        {
            @Override
            int multiply(int a, int b)
            {
                return a*b;
            }
        }.multiply(12,32);
        System.out.println("result = "+result);

        // Inner class
        FF ff = new FF();
        FF.GG gg = ff.new GG();

        // Static class
        A.ST a = new A.ST();
        a.met();

    }
}

class FF {
    private int a = 1;

    class GG {
        private void add() {
            System.out.println("va " + a);
        }
    }
}

class A {
    private String str = "Shab";

    private void met(){
        System.out.println("Riy");
    }
    protected void onlyForTest(){
        met();
    }

    class B{
        void str(){
            System.out.println(str);
            met();
            Arrays.sort(new int[5]);
        }

    }
    static class ST {
        void met() {
            System.out.println("In static class met");
        }
    }
}

class C extends A {
    void met() {
        A a = new C();
    }
}