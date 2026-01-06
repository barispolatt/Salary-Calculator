public class Employee {
    String name;
    double salary;
    double workHours;
    double hireYear;

    public Employee(String name, double salary, double workHours, double hireYear){
        this.name = name;
        this.salary = salary;
        this.workHours = workHours;
        this.hireYear = hireYear;
    }

    public double Tax(){
        if(salary < 1000){
            return 0;
        }
        else{
            return salary * 0.03;
        }
    }

    public double Bonus(){
        if(workHours<=40){
            return 0;
        }
        else{
            return (workHours - 40) * 30;
        }
    }

    public double raiseSalary(){
        if((2025 - hireYear) < 10){
            return salary * 0.05;
        }

        else if((2025 - hireYear) >= 10 && (2025 - hireYear) <20){
            return salary * 0.1;
        }

        else{
            return salary * 0.15;
        }
    }

    public String toString() {
        double tax = Tax();
        double bonus = Bonus();
        double raise = raiseSalary();
        
        double totalSalary = this.salary - tax + bonus;
        
        double totalSalaryWithRaise = this.salary + bonus + raise - tax;

        return "Name : " + this.name + "\n" +
               "Salary : " + this.salary + "\n" +
               "Weekly Working Hour : " + this.workHours + "\n" +
               "Hire Year : " + this.hireYear + "\n" +
               "Tax : " + tax + "\n" +
               "Bonus : " + bonus + "\n" +
               "Salary Raise : " + raise + "\n" +
               "Total Salary with Tax and Bonuses : " + totalSalary + "\n" +
               "Total Salary After Raise : " + totalSalaryWithRaise;
    }
}


