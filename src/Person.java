public class Person extends ClassCaller {
    private String firstName;
    private String lastName;
    private String[] completedTasks;

    public Person(String firstName, String lastName, String[] completedTasks) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.completedTasks = completedTasks;

    }

    public void show() {
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Completed tasks:");
        for (int i = 0; i < completedTasks.length; i++) {
            System.out.println("  " + (i + 1) + ". " + completedTasks[i]);
        }
    }

    public void addCompletedTask(String task) {
        for (int i = 0; i < completedTasks.length; i++) {
            if (completedTasks[i].equals("Null")) {
                completedTasks[i] = task;
                return;
            }
        }
    }


}