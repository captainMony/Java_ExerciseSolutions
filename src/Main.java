public class Main {

    public static void main(String[] args) {

        MySortingAttempts object = new MySortingAttempts();
        //brusshcho Is github up

        String[] StudentListOfCompletedTasks = {"Null","Null"};
        String[] PersonListOfCompletedTasks = {"Null"};


        Student obj1 = new Student("Simeon","Bogoev",StudentListOfCompletedTasks,4,"111225102");
        Worker obj2 = new Worker("Ivan","Ivanov", PersonListOfCompletedTasks , 150 , 40);
        Shape2D obj3 = new Shape2D(10,20);

        obj1.addCompletedTask(obj3.AskUserToSolveForArea());

           obj2.show();
           obj1.show();





    }

}
