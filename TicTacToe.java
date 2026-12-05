import java.util.*;

public class TicTacToe {

    static ArrayList<Integer> playerPositions = new ArrayList<Integer>();
    static ArrayList<Integer> cpuPositions = new ArrayList<Integer>();

    public static void main(String[] args) {
        System.out.println("'Hi..I am Hereef Lets play TicTacToe game togather!'");

        char[][] board = {
                {' ', '|', ' ', '|', ' '},
                {'-', '+', '-', '+', '-'},
                {' ', '|', ' ', '|', ' '},
                {'-', '+', '-', '+', '-'},
                {' ', '|', ' ', '|', ' '}
        };
        printBoard(board);

        Scanner input = new Scanner(System.in);
try {
        while (true) {

            System.out.println("Please Enter your podtion 1-9:");
            int playerPos = input.nextInt();

            while (playerPositions.contains(playerPos) || cpuPositions.contains(playerPositions)) {
                System.out.println("position taken! please choose other one please");
                playerPos = input.nextInt();
            }
            putPiece(board, playerPos, "player"); //start with user
            String res = checkWin();
            if (res.length() > 0) {
                System.out.println(res);
                break;
            }

            Random random = new Random();
            int cpuPosition = random.nextInt(9 ) + 1;

            while (playerPositions.contains(cpuPosition) || cpuPositions.contains(cpuPositions)) {
                System.out.println("position taken! please choose other one please");
                cpuPosition = random.nextInt(9 ) + 1;
            }
            putPiece(board, cpuPosition, "Hereef");

            printBoard(board);

            res = checkWin();
            if (res.length() > 0) {
                System.out.println(res);
                break;
            }
        }
} catch( InputMismatchException e){
            System.out.println("you have to enter number 1-9 !");
        }

    }

    public static void printBoard(char[][] board) {
        for (char row[] : board) {
            for (char col : row) {
                System.out.print(col);
            }
            System.out.println();
        }
    }

    public static void putPiece(char[][] board, int playerPos, String user) {

        char piece = ' ';

        if (user.equals("player")) {
            piece = 'X';
            playerPositions.add(playerPos);

        } else if (user.equals("Hereef")) {
            piece = 'O';
            cpuPositions.add(playerPos);
        }

        switch (playerPos) {
            case 1:
                board[0][0] = piece;
                break;
            case 2:
                board[0][2] = piece;
                break;
            case 3:
                board[0][4] = piece;
                break;
            case 4:
                board[2][0] = piece;
                break;
            case 5:
                board[2][2] = piece;
                break;
            case 6:
                board[2][4] = piece;
                break;
            case 7:
                board[4][0] = piece;
                break;
            case 8:
                board[4][2] = piece;
                break;
            case 9:
                board[4][4] = piece;
                break;
            default:
                break;
        }
    }

    public static String checkWin() {

        List firstRow = Arrays.asList(1, 2, 3);
        List secRow = Arrays.asList(4, 5, 6);
        List thirdRow = Arrays.asList(7, 8, 9);
        List firstCol = Arrays.asList(1, 4, 7);
        List secCol = Arrays.asList(2, 5, 8);
        List thirdCol = Arrays.asList(3, 6, 9);
        List leftCross = Arrays.asList(1, 5, 9);
        List rightCross = Arrays.asList(3, 5, 7);

        List<List> winning = new ArrayList<List>();

        winning.add(firstRow);
        winning.add(secRow);
        winning.add(thirdRow);
        winning.add(firstCol);
        winning.add(secCol);
        winning.add(thirdCol);
        winning.add(leftCross);
        winning.add(rightCross);

        for (List l : winning) {
            if (playerPositions.containsAll(l)) {
                return "'Congrats! you're on a whole diffrent level XD'";

            } else if (cpuPositions.containsAll(l)) {
                return "'Game over .. you did good but not better than me!'";

            } else if (playerPositions.size() + cpuPositions.size() == 9) {
                return "'No winner.. We're in the same level !'";

            }
        }

        return "";
    }

}