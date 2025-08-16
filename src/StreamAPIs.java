import java.util.*;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamAPIs {

    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();
        list.add(new Employee("Shab", 33, 'Y'));
        list.add(new Employee("Ash", 29, 'N'));
        list.add(new Employee("vava", 1, 'n'));

        List<Integer> rem = new ArrayList<>();
        list.add(new Employee("Sh", 312, 'Y'));

        for (int i = 0; i < list.size(); i++) {
            Employee e = list.get(i);
            if (e.name.startsWith("S")) {
                rem.add(i);
            }
        }

        List<String> ls = list.stream().
                        filter(employee -> employee.name.startsWith("S")).
                        map(Employee::getName).
                        collect(Collectors.toList());

        List<Employee> emp = list.stream().
                            filter(employee -> employee.name.startsWith("S")).
                            collect(Collectors.toList());

        ls.forEach(emp1 -> emp1.intern());
        emp.forEach(employee -> employee.getName());

        System.out.println("strrrrr");
        for (String str: ls) {
            System.out.println(str);
        }

        System.out.println("sdasdasddadasdasd");
        for (Employee employee: list) {
            System.out.println(employee.age + " " + employee.name + " " + employee.st);
        }

        int arr[] = {4,3,2,1};

        long count = Arrays.stream(arr).filter(i -> i % 2 == 0).count();
        System.out.println(count);

        List<Integer> la = new ArrayList<>();
        la.add(1);
        la.add(4);
        la.add(2);

        long coun = la.stream().mapToInt(i -> i).sum();
        //TODO Also pssobile --> la.stream().mapToInt(Integer::intValue).sum();
        Optional<Integer> op = la.stream().filter(i -> i == 1).findAny();
        System.out.println("la count " + coun);
        System.out.println("optional " + op.isPresent() + "get " + op.get());

        OptionalInt maxElement = la.stream().mapToInt(i -> i).max();
        System.out.println("Max element " + maxElement.getAsInt());

        int max = la.stream().max(Integer::compareTo).get();
        System.out.println("Mx element " + max);

        List<List<Integer>> lists = Arrays.asList(Arrays.asList(1,2), Arrays.asList(3,4));
        List<Integer> listOut = lists.stream().
                                flatMap(x -> x.stream()).
                                    collect(Collectors.toList());

        System.out.println("Listout ");

        for (int a : listOut) {
            System.out.print(a + " ");
        }
        System.out.println();
        int as = IntStream.range(1,5).reduce(2, (a,b) -> a + b);
        System.out.println("range " + as);

        List<String> streamGenerated = Stream.generate(() -> "DBOI").limit(10).collect(Collectors.toList());
        System.out.println(streamGenerated.size());

        System.out.println("div " + (10 / -1));
    }
}
