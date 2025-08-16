import java.util.Collections;
import java.util.List;

public class CollectionExamples {

    public static void main(String[] args) {

        ArrayList<Object> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add("Shab");
        list.add("Shab");
        list.add("Shab");
        list.add("Shab");
        list.add("Shab");



        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(3));
        System.out.println(list.get(4));
        System.out.println(list.get(5));
        System.out.println(list.get(6));
        System.out.println("Size " + list.size());

        list.remove(1);

        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(3));
        System.out.println(list.get(4));
        System.out.println(list.get(5));
        System.out.println(list.get(6));
        System.out.println("Size " + list.size());

        list.remove(5);

        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(3));
        System.out.println(list.get(4));
        System.out.println(list.get(5));
        System.out.println(list.get(6));
        System.out.println("Size " + list.size());

        List<Integer> list1 = new java.util.ArrayList<>();
        list1.add(1);
        List<Integer> asd = Collections.unmodifiableList(list1);
        System.out.println("Modifying ");
        // Throws a UnsupportedOperationException
        asd.add(2);

        for (int a : asd) {
            System.out.println(a);
        }
    }
}

// TODO Time complexities https://gist.github.com/psayre23/c30a821239f4818b0709
// TODO TreeMap uses Comparator for sorting
// TODO HashSet internally uses HashMap to eliminate duplicate values as HashMap's keys are always unique
// TODO TreeSet uses Red-Black-Trees val-structure internally
// TODO TreeSet in descending order --> use set.descendingSet();
// TODO LinkedHashMap uses a doubly-linked list to maintain the order of insertion.
//  Speed and internal implementation
//  HashSet : For operations like search, insert and delete.
//            It takes constant time for these operations on average.
//            HashSet is faster than TreeSet.
//            HashSet is Implemented using a hash table.
//  TreeSet : TreeSet takes O(Log n) for search, insert and delete which is higher than HashSet.
//            But TreeSet keeps sorted data. Also, it supports operations like higher() (Returns least higher element), floor(), ceiling(), etc.
//            These operations are also O(Log n) in TreeSet and not supported in HashSet.
//            TreeSet is implemented using a Self Balancing Binary Search Tree (Red-Black Tree).
//            TreeSet is backed by TreeMap in Java.


// TODO Data structure to store entry objects is an array named table of type Entry.
//      A particular index location in array is referred as bucket, because it can hold the first element of a linkedlist of entry objects.
//      Key object’s hashCode() is required to calculate the index location of Entry object.
//      Key object’s equals() method is used to maintain uniqueness of keys in map.
//      Value object’s hashCode() and equals() method are not used in HashMap’s get() and put() methods.
//      Hash code for null keys is always zero, and such entry object is always stored in zero index in Entry[].
//      From Java 8, there is a performance improvement for HashMap objects where there are lots of collisions in
//      the keys by using balanced trees rather than linked lists to store map entries.

class ArrayList<T> {

    Object[] element_data = {};

    int capacity = 10;

    int element_count = 0;

    ArrayList() {
        this.element_data = new Object[capacity];
    }

    Object get (int index) {
        if (index > element_count)
            throw new IndexOutOfBoundsException();

        return element_data[index];
    }

    void add(Object data) {
        if (element_count == capacity - 1) {
            Object[] new_element = new Object[capacity * 2];
            for (int i = 0; i < element_data.length && element_data[i]!=null; i++) {
                new_element[i] = element_data[i];
            }
            capacity = new_element.length;
            element_data = new_element;
        }

        element_data[element_count++] = data;
    }

    void remove(int index) {
        if (index > element_count)
            throw new IndexOutOfBoundsException();

        boolean flag = false;
        for (int i = 0; i < element_data.length; i++) {
            if (i == index) {
                flag = true;
                element_count--;
                continue;
            }
            if (flag) {
                element_data[i-1] = element_data[i];
            }
        }
    }

    int size() {
        return element_count;
    }
}
