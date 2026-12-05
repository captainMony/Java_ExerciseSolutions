import java.util.Scanner;

public class Shape2D extends ClassCaller {
    private double width;
    private double height;

    public Shape2D(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void showDimensions() {
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
    }

    public String AskUserToSolveForArea (){
        Scanner scanner = new Scanner(System.in);

        System.out.println("If Height is " + height + "And Width is: "+ width + " Then area is? Answer: ");
        double answer = width * height;

        double inputAnswer = scanner.nextDouble();

        if (answer == inputAnswer){
            System.out.println("Correct!");
            return "SolvedAreaOf2DShape";
        } else {
            return "Attempted";
        }
    }
}