import java.util.Scanner;

public class askForUserInput extends ClassCaller {
    int savedNumber;
    char savedChar;

    askForUserInput (){ super();}

    void Start (){
       System.out.println("Hello, what kind of data do you want to input: ");
       System.out.println("1: int, 2: char, 3: List Of numbers: ");

        Scanner scanner = new Scanner(System.in);
        int userNumber = scanner.nextInt();

        switch (userNumber) {
            case (1):
                this.savedNumber = scanner.nextInt();
                break;

            case (2):
                System.out.println("Case two");
                this.savedChar = scanner.next().charAt(0);
                break;

            case(3):



                break;
        }
        System.out.println("Again(1) or End(0)?");
                if(scanner.nextInt() == 1 ) {
                     Start();
                }


    }



}
