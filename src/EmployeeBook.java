public class EmployeeBook {

    private Employee[] employees = new Employee[10];

    public void printAllEmployees() {
        for (Employee employee : employees){
            if (employee != null){
                System.out.println(employee);
            }
        }
    }


    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;

        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }
            sum += employee.getSalary();
            count++;
        }
        if (count == 0) {
            return 0;
        }
        return (double) sum/count;
    }

    public void printTaxes(String taxType){
        for (Employee employee : employees){
            if (employee == null){
                break;
            }
            int salary = employee.getSalary();
            double tax;
            switch (taxType) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150){
                        tax = salary * 0.13;
                    }else if (salary <= 350){
                        tax =salary * 0.17;
                    }else{
                        tax = salary * 0.21;
                    }
                    break;
                default:
                    System.out.println("Неизвестный тип налога");
                    return;
            }
            System.out.println(employee.getFullName() + ": налог = " + tax);
        }
    }

    public void indexSalaryByDepartment(int department, int percent){
        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }
            if (employee.getDepartment() != department){
                continue;
            }
            int currentSalary = employee.getSalary();
            int newSalary = currentSalary + currentSalary * percent / 100;
            employee.setSalary(newSalary);
        }
    }


    public void findFirstEmployeeByDepartmentAndSalary(int department, int salary) {
        for (int i = 0; i < employees.length; i++){
            Employee employee = employees[i];
            if (employee == null) {
                break;
            }
            if (employee.getDepartment() == department && employee.getSalary() > salary){
                System.out.println("Порядковый номер : " + i);
                employee.printShortInfo();
                break;
            }
        }
    }

    public void printEmployeesWithSalaryLessThen(int wage, int employeeNumber){
        int i = 0;
        int found = 0;
        while (i < employees.length) {
            Employee employee = employees[i];
            if (employee == null) {
                break;
            }
            if (employee.getSalary() < wage) {
                employee.printShortInfo();
                found++;
            }
            if (found == employeeNumber) {
                break;
            }
            i++;
        }
    }

    public boolean containsEmployee (Employee employeeToFind) {
        for (Employee employee : employees){
            if (employee == null){
                break;
            }
            if (employee.equals(employeeToFind)){
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee newEmployee) {
        for (int i = 0; i < employees.length; i++){
            if (employees[i] == null){
                employees[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public Employee findEmployeeId(int id) {
        for ( Employee employee : employees) {
            if (employee == null){
                break;
            }
            if( employee.getId() == id){
                return employee;
            }
        }
        return null;
    }
}

