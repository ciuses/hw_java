class Employee {
    private String fullName;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.fullName = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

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
        System.out.println(firstBody.getFIO());
        System.out.println(firstBody.getAge());
        System.out.println(firstBody.getJob());
        System.out.println(firstBody.getSalary());



    }
}

