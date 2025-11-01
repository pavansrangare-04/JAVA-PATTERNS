import java.util.*;
public class StudentMarksMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice ;
        int marks;
        do {
            System.out.println("Enter 1 to input marks or 0 to stop:");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Entter studemt's marks (out of 100):");
                marks = sc.nextInt();

                if (marks >= 90 && marks <= 100) {
                    System.out.println("THIS IS GOOD");
                } else if (marks >= 60 && marks <= 89) {
                    System.out.println("THIS IS ALSO GOOD");
                } else if (marks >= 0 && marks <= 59) {
                    System.out.println("THIS IS GOOD AS WELL");
                }else{
                    System.out.println("INVALID MARKS!");
                }
            }

        }while (choice != 0);
        System.out.println("PROGRAM ENDED.");
    }
}

