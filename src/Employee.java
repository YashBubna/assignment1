public class Employee {

    public static final String COMPANY_NAME = "HDFC Life";
    private String name;
    private int age;
    private String city;
    private float joiningPercentage;
    private char performanceGrade;

    public Employee(String name, int age, String city, float joiningPercentage) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.joiningPercentage = joiningPercentage;
    }

    public void displayEmployeeDetails() {
        System.out.println("Welcome to " + COMPANY_NAME + "!");
        System.out.println("Employee: " + name + " | Age: " + age + " | City: " + city);
        System.out.println("Joining Percentage: " + joiningPercentage);
    }

    public void calculateGrade() {
        if (joiningPercentage > 90) {
            performanceGrade = 'A';
        } else if (joiningPercentage >= 75) {
            performanceGrade = 'B';
        } else if (joiningPercentage >= 60) {
            performanceGrade = 'C';
        } else {
            performanceGrade = 'D';
        }
        System.out.println("Performance Grade: " + performanceGrade);
    }

    public void hrFeedback() {
        switch (performanceGrade) {
            case 'A':
                System.out.println("HR Feedback: Star Performer");
                break;
            case 'B':
                System.out.println("HR Feedback: Strong Start");
                break;
            case 'C':
                System.out.println("HR Feedback: Satisfactory");
                break;
            case 'D':
                System.out.println("HR Feedback: Needs Mentorship");
                break;
            default:
                System.out.println("Invalid Grade");
        }
    }

    public void generatePrimeCodes() {
        System.out.println("\n--- Prime Employee Codes ---");
        for (int i = 2; i <= 50; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (!isPrime) continue;
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public void generateBadgePattern() {
        System.out.println("\n--- Badge Pattern ---");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void calculateCompensation() {
        float monthlyCTC = 58000.50f;
        int monthlyCTCInt = (int) monthlyCTC;
        System.out.println("\nMonthly CTC (float): " + monthlyCTC);
        System.out.println("Monthly CTC (int): " + monthlyCTCInt);

        float annualCTC = monthlyCTC * 12;
        annualCTC += 10000;
        System.out.println("Annual CTC (after bonus): " + (int)annualCTC);
    }
}
