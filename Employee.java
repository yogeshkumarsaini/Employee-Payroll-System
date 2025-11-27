public class Employee {

    private int id;
    private String name;
    private double basicSalary;
    private double hra;
    private double da;
    private double pf;

    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;

        // Calculations
        this.hra = basicSalary * 0.20;   // 20% HRA
        this.da = basicSalary * 0.10;    // 10% DA
        this.pf = basicSalary * 0.05;    // 5% PF
    }

    public double calculateGrossSalary() {
        return basicSalary + hra + da;
    }

    public double calculateNetSalary() {
        return calculateGrossSalary() - pf;
    }

    public void printPayslip() {
        System.out.println("------------ PAYSLIP ------------");
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA (20%)   : " + hra);
        System.out.println("DA (10%)    : " + da);
        System.out.println("PF (5%)     : " + pf);
        System.out.println("---------------------------------");
        System.out.println("Gross Salary: " + calculateGrossSalary());
        System.out.println("Net Salary  : " + calculateNetSalary());
        System.out.println("---------------------------------\n");
    }
}
