
import java.util.Scanner;
import java.util.Random;

public class Main {

    static int userBalance = 70;

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (userBalance > 0) {

            System.out.println();
            System.out.println("SLOT MACHINE:");
            System.out.println();

            System.out.println("Current balance: $" + userBalance);
            System.out.print("Place your bet amount: ");
            int betAmount = scanner.nextInt();

            if (betAmount > userBalance) {
                System.out.println("Not enough money");
                continue;
            } else {
                userBalance -= betAmount;
            }

            System.out.println("Spinning...");

            String[] slotsRow = spinSlotsRow();
            printSlotsRow(slotsRow);
            int payout = getPayout(slotsRow, betAmount);

            if (payout > 0) {
                System.out.println("You won: $" + payout);
                userBalance += payout;
            }

            scanner.nextLine();
            System.out.print("Do you want to play again (Y/N): ");
            String userAnswer = scanner.nextLine().toUpperCase();

            if (!userAnswer.equals("Y")) {
                break;
            }
        }

        System.out.println("GAME OVER! Your final balance is: $" + userBalance);
    }

    static String[] spinSlotsRow() {
        Random random = new Random();

        String[] slotOptions = {"🔔", "🍉", "🍋", "⭐", "🍒"};
        String[] rolledSlots = new String[3];

        for (int i = 0; i < 3; i++) {
            rolledSlots[i] = slotOptions[random.nextInt(slotOptions.length)];
        }

        return rolledSlots;
    }

    static void printSlotsRow(String[] slotsRow) {
        System.out.println(" " + String.join(" | ", slotsRow));
    }

    static int getPayout(String[] row, int betAmount) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍒" -> betAmount * 3;
                case "🍉" -> betAmount * 4;
                case "🍋" -> betAmount * 5;
                case "🔔" -> betAmount * 10;
                case "⭐" -> betAmount * 20;
                default -> 0;
            };
        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍒" -> betAmount * 2;
                case "🍉" -> betAmount * 3;
                case "🍋" -> betAmount * 4;
                case "🔔" -> betAmount * 5;
                case "⭐" -> betAmount * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍒" -> betAmount * 2;
                case "🍉" -> betAmount * 3;
                case "🍋" -> betAmount * 4;
                case "🔔" -> betAmount * 5;
                case "⭐" -> betAmount * 10;
                default -> 0;
            };
        } else {
            System.out.println("Loss");
        }

        return 0;
    }
}
