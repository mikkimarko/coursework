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
}

