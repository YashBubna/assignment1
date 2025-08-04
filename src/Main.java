//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee("Priya Mehra", 22, "Pune", 86.7f);

        emp.displayEmployeeDetails();
        emp.calculateGrade();
        emp.hrFeedback();
        emp.generatePrimeCodes();
        emp.generateBadgePattern();
        emp.calculateCompensation();
    }
}