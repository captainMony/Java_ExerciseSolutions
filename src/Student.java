public class Student extends Person {
    private int grade;
    private String facNumber; // inache e golqma stoinost
    public Student(String firstName, String lastName,String[] completedTasks, int grade, String facNumber) {
        super(firstName, lastName, completedTasks);
        this.grade = grade;
        this.facNumber = facNumber;
    }

    @Override
    public void show() {
        super.show();
        System.out.println("Grade: " + grade + "facNomer: "+ facNumber);

    }



}