public class Designer extends Employee {

        // Designer-specific data member
        private String designTool;

        // Constructor
        public Designer(int employeeId, String name,
                        double salary, String designTool) {

            super(employeeId, name, salary);

            this.designTool = designTool;
        }

        // Getter
        public String getDesignTool() {
            return designTool;
        }

        // Setter
        public void setDesignTool(String designTool) {
            if (designTool != null && !designTool.trim().isEmpty()) {
                this.designTool = designTool;
            } else {
                System.out.println("Design tool cannot be empty.");
            }
        }

        // Method overriding
        @Override
        public double calculateBonus() {
            return getSalary() * 0.12;
        }

        // Designer-specific method
        public void createDesign() {
            System.out.println("The designer creates designs using "
                    + designTool + ".");
        }
    }


