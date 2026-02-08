public class hw2 {
//    public class Employee
//    {
//        public string Name { get; set; }
//        public double BaseSalary { get; set; }
//        public string EmployeeType { get; set; } // "Permanent", "Contract", "Intern"
//    }
//
//    public class EmployeeSalaryCalculator
//    {
//        public double CalculateSalary(Employee employee)
//        {
//            if (employee.EmployeeType == "Permanent")
//            {
//                return employee.BaseSalary * 1.2; // Permanent employee gets 20% bonus
//            }
//            else if (employee.EmployeeType == "Contract")
//            {
//                return employee.BaseSalary * 1.1; // Contract employee gets 10% bonus
//            }
//            else if (employee.EmployeeType == "Intern")
//            {
//                return employee.BaseSalary * 0.8; // Intern gets 80% of the base salary
//            }
//            else
//            {
//                throw new NotSupportedException("Employee type not supported");
//            }
//        }
//    }

//    public class Employee {
//        private String name;
//        private double baseSalary;
//        private String employeeType; // Permanent, Contract, Intern
//
//        public Employee(String name, double baseSalary, String employeeType) {
//            this.name = name;
//            this.baseSalary = baseSalary;
//            this.employeeType = employeeType;
//        }
//
//        public double getBaseSalary() {
//            return baseSalary;
//        }
//
//        public String getEmployeeType() {
//            return employeeType;
//        }
//    }
//
//    class EmployeeSalaryCalculator {
//
//        public double calculateSalary(Employee employee) {
//
//            if (employee.getEmployeeType().equals("Permanent")) {
//                return employee.getBaseSalary() * 1.2;
//            } else if (employee.getEmployeeType().equals("Contract")) {
//                return employee.getBaseSalary() * 1.1;
//            } else if (employee.getEmployeeType().equals("Intern")) {
//                return employee.getBaseSalary() * 0.8;
//            } else {
//                throw new RuntimeException("Employee type not supported");
//            }
//        }
//    }

    class Employee {
        private String name;
        private double baseSalary;

        public Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public double getBaseSalary() {
            return baseSalary;
        }
    }

    interface SalaryCalculator {
        double calculateSalary(Employee employee);
    }

    class PermanentSalaryCalculator implements SalaryCalculator {
        public double calculateSalary(Employee employee) {
            return employee.getBaseSalary() * 1.2;
        }
    }

    class ContractSalaryCalculator implements SalaryCalculator {
        public double calculateSalary(Employee employee) {
            return employee.getBaseSalary() * 1.1;
        }
    }

    class InternSalaryCalculator implements SalaryCalculator {
        public double calculateSalary(Employee employee) {
            return employee.getBaseSalary() * 0.8;
        }
    }

}
