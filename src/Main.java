public class Main {

    public static void main(String[] args) {

        System.out.println("===== EMPLOYEE MANAGEMENT SYSTEM =====");

        // Creating Developer object
        Developer developer = new Developer(
                101,
                "Rahim",
                50000,
                "Java"
        );

        // Creating Designer object
        Designer designer = new Designer(
                102,
                "Karim",
                40000,
                "Adobe Photoshop"
        );

        // Encapsulation demonstration
        System.out.println("\n===== ENCAPSULATION =====");

        System.out.println("Original Salary: "
                + developer.getSalary());

        developer.setSalary(60000);

        System.out.println("Updated Salary: "
                + developer.getSalary());

        // Invalid salary
        developer.setSalary(-5000);

        System.out.println("Salary after invalid update: "
                + developer.getSalary());

        // Inheritance demonstration
        System.out.println("\n===== INHERITANCE =====");

        System.out.println("\nDeveloper Details:");
        developer.displayDetails();
        developer.writeCode();

        System.out.println("\nDesigner Details:");
        designer.displayDetails();
        designer.createDesign();

        // Method overriding demonstration
        System.out.println("\n===== DIFFERENT BONUS RATES =====");

        System.out.println("Developer Bonus: "
                + developer.calculateBonus());

        System.out.println("Designer Bonus: "
                + designer.calculateBonus());

        // Parent class references
        System.out.println("\n===== EMPLOYEE REFERENCES =====");

        Employee employee1 = developer;
        Employee employee2 = designer;

        employee1.displayDetails();
        employee2.displayDetails();

        System.out.println("\nProgram completed successfully.");
    }
}
