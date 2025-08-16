
// We pass an int to the function “change()” and as a result the change in the
// value of that integer is not reflected in the main method.
// Like C/C++, Java creates a copy of the variable being passed in the method
// and then do the manipulations. Hence the change is not reflected in the main method.
//
// How about objects or references?
//
// In Java, all primitives like int, char, etc are similar to C/C++, but all non-primitives
// (or objects of any class) are always references. So it gets tricky when we pass object
// references to methods. Java creates a copy of references and pass it to method,
// but they still point to same memory reference. Mean if set some other object to reference passed
// inside method, the object from calling method as well its reference will remain unaffected.

// But an immutable object's value cannot be changed, even if it is passed a new value.

import java.util.Arrays;

class ObjectReferences {

    int x = 50;
    int y = 100;
    // swap() doesn't swap i and j
    public static void swap(Integer i, Integer j)
    {
        Integer temp = new Integer(i);
        i = j;
        j = temp;
    }

    // Still won't change because primitives are strictly
    // pass by value
    public static void swapPrimitives(int i, int j)
    {
        i = 20;
        j = 10;
    }

    // This doesn't change the reference, it only
    // changes member of object referred by reference
    private static void swapWithoutChangingReferences(ObjectReferences objectReferences) {
        objectReferences.x = 100;
        objectReferences.y = 50;
    }

// TODO

    public static void main(String[] args)
    {
        Integer i = new Integer(10);
        Integer j = new Integer(20);
        swap(i, j);
        // Since we are changing the references inside swap
        // method the values do no impact inside main method
        System.out.println("i = " + i + ", j = " + j);

        swapPrimitives(10, 20);
        System.out.println("i = " + i + ", j = " + j);

        ObjectReferences objectReferences = new ObjectReferences();
        swapWithoutChangingReferences(objectReferences);
        System.out.println("x = " + objectReferences.x + ", y = " + objectReferences.y);
    }

    //Shallow Copy
    //
    // Whenever we use default implementation of clone method we get shallow copy of object means it creates new instance
    // and copies all the field of object to that new instance and returns it as object type, we need to explicitly cast it
    // back to our original object. This is shallow copy of the object.
    // clone() method of the object class support shallow copy of the object.
    // If the object contains primitive as well as nonprimitive or reference type variable in shallow copy,
    // the cloned object also refers to the same object to which the original object refers as only
    // the object references gets copied and not the referred objects themselves.

    //code illustrating shallow copy
    public class Shallow {

        private int[] data;

        // makes a shallow copy of values
        public Shallow(int[] values) {
            data = values;
        }

        public void showData() {
            System.out.println( Arrays.toString(data) );
        }
    }

    // Deep Copy
    //
    // Whenever we need own copy not to use default implementation we call it as deep copy,
    // whenever we need deep copy of the object we need to implement according to our need.
    // So for deep copy we need to ensure all the member class also implement the
    // Cloneable interface and override the clone() method of the object class.
    // A deep copy means actually creating a new array and copying over the values.


    // Code explaining deep copy
    public class Deep {

        private int[] data;

        // altered to make a deep copy of values
        public Deep(int[] values) {
            data = new int[values.length];
            for (int i = 0; i < data.length; i++) {
                data[i] = values[i];
            }
        }

        public void showData() {
            System.out.println(Arrays.toString(data));
        }
    }

} 