import java.util.*;

// CO2: Abstract Data Type (ADT)
// Student class used to store student information such as name, age, CGPA, etc.
class Student {
    String name;
    int age;
    double cgpa;
    double percentage;
    String category;
    double income;

    // CO2: Constructor used to initialize student data
    Student(String name, int age, double cgpa, double percentage, String category, double income) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        this.percentage = percentage;
        this.category = category;
        this.income = income;
    }
}

public class dsa {

    // CO4: Java Collections Framework
    // Scanner object used to read user input dynamically
    static Scanner sc = new Scanner(System.in);

    // CO1: Algorithm Implementation
    // Eligibility checking algorithm using decision making
    public static void checkEligibility() {

        System.out.println("\n--- Enter Your Information ---");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Enter 12th Percentage: ");
        double percentage = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Family Income: ");
        double income = sc.nextDouble();

        // CO2: Creating object of Student ADT
        Student s = new Student(name, age, cgpa, percentage, category, income);

        // CO1: Conditional algorithm for eligibility verification
        if(age >= 18 && age < 25 &&
           cgpa > 8.5 &&
           percentage >= 60 &&
           income < 200000 &&
           (category.equalsIgnoreCase("General") ||
            category.equalsIgnoreCase("OBC") ||
            category.equalsIgnoreCase("SC") ||
            category.equalsIgnoreCase("ST") ||
            category.equalsIgnoreCase("EWS"))) {

            System.out.println("\nCongratulations! You are eligible for the scholarship.");

        } else {
            System.out.println("\nSorry! You are not eligible for the scholarship.");
        }
    }

    // CO5: Practical Application of Data Structures
    // Displaying scholarship requirements
    public static void showRequirements() {

        System.out.println("\n--- Scholarship Requirements ---");

        System.out.println("Age Requirement: Must be above 18 and below 25 years.");
        System.out.println("CGPA Requirement: CGPA must be above 8.5.");
        System.out.println("12th Percentage Requirement: Minimum 60%.");
        System.out.println("Category: General / OBC / SC / ST / EWS.");
        System.out.println("Income Requirement: Family income must be below 2,00,000.");
    }

    // CO5: Real world application support information
    public static void showHelp() {

        System.out.println("\n--- Help & FAQs ---");

        System.out.println("How do I check my eligibility?");
        System.out.println("Fill in all the required information and run the eligibility check.");

        System.out.println("\nWhat is CGPA?");
        System.out.println("CGPA is the cumulative grade point average calculated on a 10-point scale.");

        System.out.println("\nWhat documents are required?");
        System.out.println("12th marksheet, income certificate, age proof, and category certificate.");
    }

    // CO6: Application development in Data Structures
    // Information about the scholarship program
    public static void showAbout() {

        System.out.println("\n--- About Scholarship Program ---");

        System.out.println("Mission: Provide financial support to meritorious students.");
        System.out.println("Vision: Enable equal access to higher education.");
        System.out.println("Students aged 19-24 with CGPA > 8.5 and income < 2 lakhs can apply.");
    }

    // CO6: Complete menu driven application
    // Integrating multiple DS concepts in one program
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====== Scholarship Eligibility Checker ======");
            System.out.println("1. Check Eligibility");
            System.out.println("2. Requirements");
            System.out.println("3. Help");
            System.out.println("4. About Us");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            // CO3: Control structure using switch-case for menu operations
            switch(choice) {

                case 1:
                    checkEligibility();
                    break;

                case 2:
                    showRequirements();
                    break;

                case 3:
                    showHelp();
                    break;

                case 4:
                    showAbout();
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 5);
    }
}