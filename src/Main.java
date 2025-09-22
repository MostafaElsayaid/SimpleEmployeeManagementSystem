import com.ems.DataBase.DataBaseConnector;
import com.ems.controller.EmployeeController;

import java.sql.Connection;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static int mainMenu(){
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        System.out.println("-------------------------"
                + "Mostafa Employee"
                + " Management System"
                + "-------------------------\n");

        System.out.println("Available Options:\n");
        System.out.print("Build Table         (1)\n");
        System.out.print("Insert New Entry    (2)\n");
        System.out.print("Delete Entry        (3)\n");
        System.out.print("Search a Record     (4)\n");
        System.out.print("Exit                (5)\n");
        try {
            choice = scanner.nextInt();
        }catch (InputMismatchException e){
            System.out.println("Please enter a valid choice");
            System.out.println(e.getMessage());
        }
        return choice;
    }
    public static void main(String[] args) {
        Connection con = DataBaseConnector.makeConnector().getConnection();
        boolean flag = true;
        while (flag){
            int choiceFromMainMenu = mainMenu();
            if (choiceFromMainMenu >= 1 && choiceFromMainMenu <=5){
                if (choiceFromMainMenu == 5){
                    System.out.println("See you later !!");
                    flag =false;
                }
                EmployeeController ec = new EmployeeController(choiceFromMainMenu,con);
                ec.startEmployeeController();

            }else {
                System.out.println("Invalid choice please enter number between 1 and 5");
            }
        }

    }
}