public class Employee {

        // Private data members
        private int employeeId;
        private String name;
        private double salary;

        // Constructor
        public Employee(int employeeId, String name, double salary) {
            this.employeeId = employeeId;
            this.name = name;
            setSalary(salary);
        }

        // Getter for employee ID
        public int getEmployeeId() {
            return employeeId;
        }

        // Getter for name
        public String getName() {
            return name;
        }

        // Setter for name
        public void setName(String name) {
            if (name != null && !name.trim().isEmpty()) {
                this.name = name;
            } else {
                System.out.println("Name cannot be empty.");
            }
        }

        // Getter for salary
        public double getSalary() {
            return salary;
        }

        // Setter for salary
        public void setSalary(double salary) {
            if (salary > 0) {
                this.salary = salary;
            } else {
                System.out.println("Salary must be greater than zero.");
            }
        }

        // Calculate bonus
        public double calculateBonus() {
            return salary * 0.10;
        }

        // Display employee information
        public void displayDetails() {
            System.out.println("Employee ID: " + employeeId);
            System.out.println("Name: " + name);
            System.out.println("Salary: " + salary);
            System.out.println("Bonus: " + calculateBonus());
        }
    }


