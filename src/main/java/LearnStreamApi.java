import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    private String fullName;
    private int age;
    private String department;
    private double salary;

    //Setter
    public Employee(String name, int age, String department, double salary) {
        this.fullName = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    //Getters
    public String getFIO() {
        return this.fullName;
    }
    public Integer getAge() {
        return this.age;
    }
    public String getJob() {
        return this.department;
    }
    public Double getSalary() {
        return this.salary;
    }

}


public class LearnStreamApi {
    public static void main(String[] args) {

        Employee firstBody = new Employee("Уася", 15, "Уборка", 0.5);
//        System.out.println(firstBody.getFIO());
//        System.out.println(firstBody.getAge());
//        System.out.println(firstBody.getJob());
//        System.out.println(firstBody.getSalary());
        Employee secondBody = new Employee("Галя", 117, "Убиств", 100.42);
        Employee thirdBody = new Employee("Ержан", 32, "Пельменей", 64.13);
        Employee fourthBody = new Employee("Серёга", 36, "Пельменей", 74.90);
        Employee fifthBody = new Employee("Татьяна Егоровна", 39, "Уборка", 158.07);

        ArrayList<Employee> myEmployeeList = new ArrayList<>();
        myEmployeeList.add(firstBody);
        myEmployeeList.add(secondBody);
        myEmployeeList.add(thirdBody);
        myEmployeeList.add(fourthBody);
        myEmployeeList.add(fifthBody);
//        System.out.println(myEmployeeList);

        for (Employee pers : myEmployeeList) {
//            System.out.println("ФИО " + pers.getFIO() + " Возраст: " + pers.getAge() + "Место рааботы " + pers.getJob() + "Зэпка: " + pers.getSalary());
            System.out.println("ФИО: " + pers.getFIO() + " Зэпка: " + pers.getSalary());
        }

        List<Employee> myEmployeeListSorted = new ArrayList<>();

        myEmployeeListSorted = myEmployeeList.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());

        System.out.println("----------------------------------------------------------------");
        for (Employee persNew : myEmployeeListSorted) {
//            System.out.println("ФИО " + persNew.getFIO() + " Возраст: " + persNew.getAge() + "Место рааботы " + persNew.getJob() + "Зэпка: " + persNew.getSalary());
            System.out.println("ФИО: " + persNew.getFIO() + " Зэпка: " + persNew.getSalary());
        }
    }
}

