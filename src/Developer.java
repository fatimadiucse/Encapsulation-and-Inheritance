public class Developer extends Employee {

        // Developer-specific data member
        private String programmingLanguage;

        // Constructor
        public Developer(int employeeId, String name,
                         double salary, String programmingLanguage) {

            super(employeeId, name, salary);

            this.programmingLanguage = programmingLanguage;
        }

        // Getter
        public String getProgrammingLanguage() {
            return programmingLanguage;
        }

        // Setter
        public void setProgrammingLanguage(String programmingLanguage) {
            if (programmingLanguage != null
                    && !programmingLanguage.trim().isEmpty()) {

                this.programmingLanguage = programmingLanguage;
            } else {
                System.out.println("Programming language cannot be empty.");
            }
        }

        // Method overriding
        @Override
        public double calculateBonus() {
            return getSalary() * 0.15;
        }

        // Developer-specific method
        public void writeCode() {
            System.out.println("The developer writes code using "
                    + programmingLanguage + ".");
        }
    }


