public class Worker extends Person {
    private double dailyWage;   // "надница"
    private double hoursWorked; // "изработени часове"

    public Worker(String firstName, String lastName, String[] completedTasks , double dailyWage, double hoursWorked) {
        super(firstName, lastName, completedTasks);
        this.dailyWage = dailyWage;
        this.hoursWorked = hoursWorked;
    }


    // Calculates how much the worker gets for 1 hour of work
    public double calculateWagePerHour() {
        if (hoursWorked == 0) {
            return 0;
        }
        return dailyWage / hoursWorked;
    }

    @Override
    public void show() {
        super.show();
        System.out.println("Daily wage: " + dailyWage);
        System.out.println("Hours worked: " + hoursWorked);
        System.out.println("Wage per hour: " + calculateWagePerHour());
    }
}