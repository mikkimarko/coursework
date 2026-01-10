public class Employee {

    private static int counter = 1;

    private int id;
    private String fullName;
    private int department;
    private int salary;

    public Employee(String fullName, int department, int salary){
        this.id = counter;
        counter++;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }


    public int getId(){
        return this.id;
    }

    public String getFullName(){
        return this.fullName;
    }

    public int getDepartment(){
        return this.department;
    }

    public int getSalary() {
        return salary;
    }


    public void setDepartment(int department) {
        this.department = department;
    }


    public void setSalary(int salary){
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }

        if (o == null || getClass() != o.getClass()){
            return false;
        }

        Employee employee = (Employee) o;

        return salary == employee.salary;
    }

    public void printShortInfo(){
        System.out.println("ФИО: " + fullName + ", зарплата: " + salary);
    }

    @Override
    public String toString(){
        return "Employee {" +
                "id = " + id +
                ", fullName = '" + fullName +
                ", department = " + department +
                ", salary = " + salary +
                '}';
    }

}

