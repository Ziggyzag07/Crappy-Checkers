import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean exit = false;
        Board.initBoard();
        Players player0 = new Players(0);
        Players player1 = new Players(1);
        Board.printBoard();
        while (!exit){
            System.out.println("would you like to exit?");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine();
            if (input.equals("exit")){
                exit = true;
            }
            else{
                System.out.println("Wrong Command");
            }
        }
    }
}
