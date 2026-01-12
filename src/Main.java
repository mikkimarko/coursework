//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        EmployeeBook employeeBook = new EmployeeBook();

        System.out.println(employeeBook.addEmployee(new Employee("Иванов Иван Иванович", 1, 100)));
        System.out.println(employeeBook.addEmployee(new Employee("Алексеев Алексей Алексеевич", 2, 250)));
        System.out.println(employeeBook.addEmployee(new Employee("Василенко Василий Васильевич", 3, 150)));
        System.out.println(employeeBook.addEmployee(new Employee("Науменко Екатерина Антоновна", 4, 50)));
        System.out.println(employeeBook.addEmployee(new Employee("Николаева Анна Николавена", 5, 450)));
        System.out.println(employeeBook.addEmployee(new Employee("Тарасенко Виктория Ефимовна", 1, 300)));
        System.out.println(employeeBook.addEmployee(new Employee("Дмитриенко Лмитрий Павлов", 2, 200)));
        System.out.println(employeeBook.addEmployee(new Employee("Жданюк Василиса Артуровна", 3, 150)));
        System.out.println(employeeBook.addEmployee(new Employee("Евдокимов Терентий Святославович", 4, 400)));
        System.out.println(employeeBook.addEmployee(new Employee("Андрюшкевич Вероника Авдосьевна", 5, 350)));
        System.out.println(employeeBook.addEmployee(new Employee("Лишний сотрудник", 1, 100)));

    }
}