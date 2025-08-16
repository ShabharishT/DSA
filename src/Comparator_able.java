import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparator_able {

    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();
        list.add(new Employee("Shab", 33, 'Y'));
        list.add(new Employee("Ash", 29, 'N'));
        list.add(new Employee("vava", 1, 'n'));
        Collections.sort(list);

        for (Employee employee: list) {
            System.out.println(employee.age + " " + employee.name + " " + employee.st);
        }

        Collections.sort(list, new EmployeeComparator());

        for (Employee employee: list) {
            System.out.println(employee.age + " " + employee.name + " " + employee.st);
        }
    }

}

class Employee implements Comparable {
    String name;
    int age;
    char st;

    public String getName() {
        return this.name;
    }

    Employee(String name, int age, char st) {
        this.name = name;
        this.age = age;
        this.st = st;
    }

    @Override
    public int compareTo(Object o) {
//        if (age > o.age)
//            return 1;
//        else if (age < o.age)
//            return -1;
//        else
//            return 0;

//        return name.compareTo(o.name);
        Employee e = (Employee) o;
        if(st > e.st)
            return 1;
        else if (st < e.st)
            return -1;
        else
            return 0;
    }
}

class EmployeeComparator implements Comparator<Employee> {
    public int compare(Employee e1, Employee e2) {
//        if (e1.age > e2.age)
//            return 1;
//        else if (e1.age < e2.age)
//            return -1;
//        else
//            return 0;
        return Integer.compare(e1.age, e2.age);
    }
}

