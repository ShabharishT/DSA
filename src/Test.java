import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Array;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.*;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.IntStream;


public class Test {
    public static void main(String[] args) {

        String a = "/unifiedconfig/config/datacenter";
        String b = "/unifiedconfig/config/datacenter/12345";
        a+="/";

        String asdd = "https%3A%2F%2Fsvluc-hds-001.cisco.com%2Fcceadmin%2FContainer.jsp%3Fgadget%3DsingleSignOn.jsp%3A%2F%2Fsvluc-hds-001.cisco.com";
        String sv = asdd.substring(0, asdd.indexOf("cceadmin") - 3);

        System.out.println("asdas " + sv);

        String url = b.substring(a.length(), b.length());
        //System.out.println(url);

        String sa = "CVP.main.ICM_gateways_0";

        String as[] = sa.split("\\.");

        System.out.println(sa.startsWith("CVP"));

        System.out.println(sa.endsWith("gateways_0"));

        String asas = "sadf:sdF:ASDF";

        String das = asas.substring(0, asas.indexOf(":"));

        System.out.println("das " + das);


        if(as[2] == "ICM"){

            if(as[3] == "vruConnectionPort"){
                //setter
            }
        }


        Map<String, Set<Integer>> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        set.add(17);
        map.put("Shab", set);
        Set<Integer> set1 = new HashSet<>();
        set1.add(20);
        set1.add(30);
        set1.add(40);
        map.put("awed", set1);

        System.out.println("map " + map);

        long count = set1.stream().filter(i -> i > 25).count();
        System.out.println("Stream API count in capitalsList " + count);

        class Hello {
            int date;
            String name;

            Hello (int date, String name) {
                this.date = date;
                this.name = name;
            }
        }

        String dtrr = "hello";
        dtrr = dtrr.replace('s', 'e');
        List<Hello> helloList = new ArrayList<>();
        helloList.add(new Hello(25, "Shab"));
        helloList.add(new Hello(35, "sasd"));
        helloList.add(new Hello(45, "itpty"));
        helloList.add(new Hello(55, "hthtsd"));

        long nameCount = helloList.stream().filter(i -> i.name.startsWith("s")).count();
        System.out.println("Stream API name count " + nameCount);

        for(Map.Entry<String, Set<Integer>> entry: map.entrySet()) {
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
        Iterator it = map.entrySet().iterator();

        while(it.hasNext()) {
            System.out.println("next " + it.next());
        }

        List<String> list = new ArrayList<>();
        list.add("s");
        list.add("d");

        check(list);

        String auth = "Basic asdasdasdasdasdasdad";
        String split = auth.substring(6);
        int numb = '9' - '0';
        System.out.println(numb);

        System.out.println("split " + split);

        String str = "123";

        char asads = str.charAt(0);

        String path = "root/a 1.txt(abcd) 2.txt(efgh)";

        String[] ar = path.split(" ");

        for (int q = 1; q < ar.length; q++) {
            String fileName = ar[q].substring(0, ar[q].indexOf("("));
            String content = ar[q].substring(ar[q].indexOf("(") + 1, ar[q].indexOf(")"));

            System.out.println();
        }



        String username ="boston@berlin.icm";
        String spl = username.split("@")[0];
        System.out.println("spl " + spl);

        String fileName = "en_ALL.xml";
        Set<Locale> locales = new HashSet<Locale>(10);

        String localString = fileName.substring(fileName.indexOf('_') + 1, fileName.lastIndexOf('.'));
        String[] localeLanguageCountrySplit = localString.split("_");
        if (localeLanguageCountrySplit.length > 1) {
            locales.add(new Locale(localeLanguageCountrySplit[0], localeLanguageCountrySplit[1]));
        }

        List<String> stringList = new ArrayList<>();
        stringList.add("shab");
        stringList.add("Ash");

        String str2 = "SHAB";
        String str1 = "shabharish";

        System.out.println("1st contains " + str2.contains(str1));

        System.out.println("2nd contains " + str1.contains(str2));

        System.out.println("string capitalsList "  + stringList.contains(str.toLowerCase()));

        stringList.addAll(list);

        Iterator it1 = stringList.iterator();
        while(it1.hasNext()) {
            System.out.println("string capitalsList after adding capitalsList " + it1.next());
        }

        for(Locale locale: locales) {
            System.out.println("locales " + locale);
        }

        try {
            InetAddress.getByName("10.10.10.10.xXx").isReachable(1000);
        } catch(UnknownHostException e) {
            System.out.println("Invalid inetAdrtess");
        } catch (IOException e) {
            System.out.println("IO exception");
            e.printStackTrace();
        }

        String enc2 = "{enc:2}b132fcb7bcf32f7d1e9697c408e561bcc16670845a8619b042e7d52b830c976f19b042e7d52b830c";

        String sub = enc2.substring(71);
        System.out.println(sub + "len " + sub.length());


        int search = 17;

        int[] arr = {1, 6, 10, 11, 17, 18, 24, 28};

        int low = 0;
        int high = arr.length - 1;
        int mid = 0;

        while (low <= high) {
            mid = (low + high) / 2;

            if (arr[mid] == search)
                break;

            if (search <= arr[mid])
                high = mid - 1;

            else if (search >= arr[mid])
                low = mid + 1;
        }

        System.out.println("Element in the index " + mid);

//        int [] res1 = primeToComposite();
//
//        for (int aa: res1) {
//            System.out.print(aa + " ");
//        }

//        Inter inter = () -> {
//            System.out.println("Hi");
//        };
//        inter.hello();

        ABS abs = (z,p) -> (z+p);
        System.out.println(abs.add(10, 20));

        Set set2 = new TreeSet();
        set2.add(1);

        List list1 = new ArrayList();
        list1.add(null);
        list1.add(null);

        for (Object obj : set2) {
            System.out.println("set " + obj);
        }

        for (Object obj : list1) {
            System.out.println("capitalsList " + obj);
        }

        double dd = 1/2d;
        double ff = 1/4d;

        double gg = 1/dd * 1/ff;
        System.out.println(1 + "/" + gg);

        List<Integer> list2 = new ArrayList<>();
        list2.add(20);
        list2.add(30);
        list2.add(10);
        list2.add(5);

        List<Integer> list3 = new ArrayList<>();
        System.out.println("Checkingggg ");
//        for (int sas : list3) {
//            System.out.println(sas);
//        }
        list3.addAll(list2);
        list3.remove(3);

        for (int sas : list2) {
            System.out.print(sas + " ");
        }
        System.out.println();

        System.out.println("List stream sum " + list2.stream().filter(i -> i % 2 == 0).count());
    }

    private static boolean check(List<String> list) {
        for(String str: list) {
            return false;
        }
        return true;
    }

    // For example : Input: [2, 3, 5] Output : [1, 2, 3, 5, 6, 10, 15, 30]
    private static int[] primeToComposite() {
        int arr[] = {2,3,5};
        String words[] = {"sg", "as", "df"};
        Arrays.sort(words);
        int res[] = new int[(arr.length * 2) + 1];

        int i = 0;
        for (;i<arr.length; i++) {
            int mult = 1;
            for (int j = 0; j < arr.length; j++) {
                if (j != i) {
                    mult *= arr[j];
                    res[i] = mult;
                }
            }
        }
        System.arraycopy(arr, 0, res, i, arr.length);
        i += arr.length;
        res[i++] = 1;
        res[i] = arr[0] * arr[1] * arr[2];
        return res;
    }

    interface Inter {
        static void hello() {

        };

        default void hi() {

        }

        // both together not possible
//        static default void hoo() {
//
//        }
    }

    static class StackObj <E> {
        Stack<E> s = new Stack<>();

        public void push(E obj) {
            s.push(obj);
        }

        public E pop() {
            return s.pop();
        }
    }

    static class OutputImpl {
        public static void main(String[] args) {
            StackObj s = new StackObj();
            s.push("Hello");
            System.out.println(s.pop());
        }
    }

    static class InterImpl implements Inter {

        int val = 10;

        public static void main(String[] args) {
            InterImpl inter = new InterImpl();
            System.out.println(inter.val);
            System.out.println("Hellooooo");

            final List<String> list = new ArrayList<>();
            list.add("HI");

            List<String> list2 = new ArrayList<>();
            //list= list2;

            System.out.println(list.size());

            class A {
                final String str = "Shab";
            }
        }
    }

//    abstract class ABS {
//        abstract void add(int a, int b);
//    }
    interface ABS {
        int add(int a, int b);
        default int sum(int a, int b) {
            return a - b;
        }
    }

    static class DefaultImplementation implements ABS {

        public int add (int a, int b) {
            System.out.println("Default implementation");
            return a + b;
        }

        public static void main(String[] args) {
            ABS abs = new DefaultImplementation();
            System.out.println(abs.add(1,2));
        }
    }
//
//    //5 3.5 5 2.5 4
    static class ABC {
     static AtomicLong at = new AtomicLong();
        public static void main(String[] args) {
            int arr[] = cutTheSticks(new int[] {5,4,4,2,2,8});
            System.out.println("Sticks cut " + Arrays.toString(arr));

            getNext();
            System.out.println(at);
            getNext();
            System.out.println(at);
            getNext();

            System.out.println(at);
        }

        private static long getNext() {
            return at.incrementAndGet();
        }

    static int[] cutTheSticks(int[] arr) {
        List<Integer> res = new ArrayList<>();
        boolean flag = false;

        while (!flag) {

            int min = Integer.MAX_VALUE;
            int count = 0;

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0 && arr[i] < min) {
                    min = arr[i];
                }
            }

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0 && arr[i] - min >= 0) {
                    count++;
                    arr[i] = arr[i] - min;
                }
            }

            res.add(count);
            boolean isComplete = true;

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0) {
                    isComplete = false;
                    break;
                }
            }

            if (isComplete) {
                flag = true;
            }
        }

        int cut[] = new int[res.size()];
        for (int i = 0; i < cut.length; i++) {
            cut[i] = res.get(i);
        }
        return cut;
    }
    }

    static class Demo {
        static class Node {
            Node next;
            int val;

            Node (int val) {
                this.val = val;
            }
        }

        static void reverseListTillNElements(Node node, int n) {

            System.out.println("Before ");
            print(node);

            Node head = node;
            Node current = node;
            Node firstPointer = null;
            Node lastPointer = null;
            int size = 0;

            while (current != null) {
                current = current.next;
                if (size == n - 1) {
                    firstPointer = current;
                }
                size++;
            }

            current = node;

            Node prev = null, next = null;
            int count = 0;

            while (current != null && count < n) {
                next = current.next;
                current.next = prev;
                prev = current;
                current = next;

                count++;
            }

            head = prev;

            while (prev.next != null) {
                prev = prev.next;
            }

            prev.next = firstPointer;
            current = head;

            for (int i = 1; i < size - n; i++) {
                current = current.next;
            }

            lastPointer = current;
            current = current.next;
            prev = null;
            next = null;

            while (current != null) {
                next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }

            lastPointer.next = prev;

            System.out.println("After ");
            print(head);
        }

        public static void main(String[] args) {

            Node root = new Node(1);
            root.next = new Node(2);
            root.next.next = new Node(3);
            root.next.next.next = new Node(4);
            root.next.next.next.next = new Node(5);
            root.next.next.next.next.next = new Node(6);
            root.next.next.next.next.next.next = new Node(7);
            root.next.next.next.next.next.next.next = new Node(8);

            reverseListTillNElements(root, 3);
        }

        static void print(Node node) {

            while (node != null) {
                System.out.print(node.val + " ");
                node = node.next;
            }
        }
    }



    // 3 threads T1 T2 T3
    // T1 T2 T3
    // Only one thread will be running
    // Business logic

    static class ThreadExamples {

        public static void main(String[] args) throws InterruptedException {

            ThreadExamples threadExamples = new ThreadExamples();

            SequentialRun sequentialRun0 = new SequentialRun(threadExamples, 0);
            SequentialRun sequentialRun1 = new SequentialRun(threadExamples, 1);
            SequentialRun sequentialRun2 = new SequentialRun(threadExamples, 2);

            Thread T1 = new Thread(sequentialRun0);
            Thread T2 = new Thread(sequentialRun1);
            Thread T3 = new Thread(sequentialRun2);

            T1.start();
           // T1.join();

            T2.start();
            //T2.join();

            T3.start();
            //T3.join();



        }
    }

     static class SequentialRun implements Runnable {
        ThreadExamples threadExamples;
        int MAX = 10;
        static int numb;
        int threadNumb;

        public SequentialRun(ThreadExamples threadExamples, int numb) {
            this.threadExamples = threadExamples;
            this.threadNumb = numb;
        }

        @Override
        public void run() {
            System.out.println("Beforeeee " + threadNumb);

            synchronized (threadExamples) {
                while (numb < MAX - 2) {
                    while (numb % 3 != threadNumb) {
                        System.out.println("Before printing " + Thread.currentThread().getName() + " " + threadNumb);
                        try {
                            threadExamples.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    printElements();
                    System.out.println("After printing " + Thread.currentThread().getName() + " " + ++numb);
                    threadExamples.notifyAll();
                }
            }
        }

        void printElements() {
             try {
                 Thread.sleep(1000);

                 for(int i = 1; i <= 10; i++) {
                     System.out.print(i + " ");
                 }
                 System.out.println();

             } catch (InterruptedException e) {
                 e.printStackTrace();
             }
         }
    }
}



