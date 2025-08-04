public class Employee{
    private String employeeName;
    private String employeeDesignation;
    private int employeeSalary;
    private String employeeDOB;

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    public String getEmployeeDOB() {
        return employeeDOB;
    }

    public void setEmployeeDOB(String employeeDOB) {
        this.employeeDOB = employeeDOB;
    }

    public int getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(int employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public String getEmployeeDesignation() {
        return employeeDesignation;
    }

    public void setEmployeeDesignation(String employeeDesignation) {
        this.employeeDesignation = employeeDesignation;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    private String employeeAddress;

    public void displayEmployeeDetails() {
        System.out.println("Name: " + employeeName);
        System.out.println("Designation: " + employeeDesignation);
        System.out.println("Salary: " + employeeSalary);
        System.out.println("DOB: " + employeeDOB);
        System.out.println("Address: " + employeeAddress);
    }


}