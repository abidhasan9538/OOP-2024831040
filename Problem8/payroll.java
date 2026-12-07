// Practice Problem 08(a)
class Employee {
    String name;
    int id;
    String department;

    Employee(String name, int id, String department){
        this.name = name;
        this.id = id;
        this.department = department;
    }

    double calculatePay(){
        return 0;
    }

    void display(){
        System.out.println(id + " | " + name + " | " + department + " | Pay: " + calculatePay());
    }
}

class FullTimeEmployee extends Employee {
    double fixedSalary;

    FullTimeEmployee(String name, int id, String department, double fixedSalary){
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    double calculatePay(){
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked){
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculatePay(){
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {
    String projectName;
    double contractAmount;

    ContractEmployee(String name, int id, String department, String projectName, double contractAmount){
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    double calculatePay(){
        return contractAmount;
    }
}

public class payroll {
    public static void main(String[] args){
        // Dynamic method dispatch: Employee reference, subclass objects
        Employee[] employees = {
            new FullTimeEmployee("Abid", 1, "Engineering", 50000),
            new PartTimeEmployee("Rafi", 2, "Support", 300, 40),
            new ContractEmployee("Sara", 3, "Design", "Website Revamp", 75000)
        };

        double total = 0;
        for(Employee e : employees){
            e.display();
            total += e.calculatePay();
        }
        System.out.println("Total payroll: " + total);
    }
}
