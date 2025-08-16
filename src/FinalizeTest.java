import java.lang.reflect.Field;
import java.lang.reflect.Method;

class FinalizeTest {
    private int j=12;
    private void add()
    {
        j=j+12;
        System.out.println("J="+j);
    }
    // Finalize is used to perform clean up processing just before an object is garbage collected.
    // Finalize cleans up objects if there is an object created without new
    public void finalize()
    {
        System.out.println("Object is garbage collected");
    }
    public static void main(String[] args) {
        new FinalizeTest().add();
        System.gc();
        new FinalizeTest().add();
        new FinalizeTest().add();
        new FinalizeTest().add();
        new FinalizeTest().add();
    }
}

class Reflection {
    public static void main(String[] args) throws Exception {

        Class c = Class.forName("FinalizeTest");
        Object o = c.newInstance();
        Method m = c.getDeclaredMethod("add", null);
        m.setAccessible(true);
        m.invoke(o, null);

        Field f = c.getDeclaredField("j");
        f.setAccessible(true);
        Object value = f.get(o);
        System.out.println("Int value " + value);

        Integer i = new Integer(1);
        Integer j = new Integer(1);

        System.out.println("2 integer values are equal " + (i == j)); // false
        System.out.println("2 integer values are equal " + (i.equals(j)));
    }
}