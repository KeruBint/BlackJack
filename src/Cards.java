import java.util.Random;
import java.util.Scanner;
public class Cards {

    private static Random random = new Random();
    private static Scanner scanner = new Scanner(System.in);
    private static Object[] playerCard;
    private static Object[] computerCard; 
    private static String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
    private static String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
    private static int playerMax;
    private static int computerMax;
    private static int playerValue;
    private static int computerValue;
    public static void main(String[] args) {      

        System.out.println("Welcome to the card game!");
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        playerCard = new Object[4];
        computerCard = new Object[4];
        for (int i=0; i<2; i++) {
            playerCard[i] = ranks[random.nextInt(ranks.length)] + " of " + suits[random.nextInt(suits.length)];
            computerCard[i] = ranks[random.nextInt(ranks.length)] + " of " + suits[random.nextInt(suits.length)];
            playerMax = i + 1;
            computerMax = i + 1;
        }

        
        System.out.println(playerName + ", you drew: " + playerCard[0] + " and " + playerCard[1]);
        for (int i = 0; i < 2; i++) {
            if (playerCard[i].toString().startsWith("Ace")) {
                System.out.println("You have an Ace! Do you want to count it as 1 or 11? (1/11)");
                String choice = scanner.nextLine();
                if (choice.equals("1")) {
                    playerCard[i] = 1;
                } 
                else {
                playerCard[i] = 11;
                 }
            } 
        }
        System.out.println("Computer drew: " + computerCard[0]);
        
        while (true) {
        System.out.println("Do you want to hit or stand? (hit/stand)");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("hit")) {
           hit();
        }
        else {
            System.out.println("You chose to stand!");
            break;
        }
    }
    
    System.out.println("Computer's card is: " + computerCard[0] + " and " + computerCard[1]);
        for (int i = 0; i < playerMax; i++) {
            if (playerCard[i] instanceof Integer) {
                playerValue += (Integer) playerCard[i];
            } else {
                String rank = playerCard[i].toString().split(" ")[0];
                if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")) {
                    playerValue += 10;
                } else {
                    playerValue += Integer.parseInt(rank);
                }
            }
        }
        for (int i = 0; i < computerMax; i++) {
            if (computerCard[i] instanceof Integer) {
                computerValue += (Integer) computerCard[i];
            } else {
                String rank = computerCard[i].toString().split(" ")[0];
                if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")) {
                    computerValue += 10;
                }
                else if (rank.equals("Ace")) {
                    if (computerValue + 11 > 21) {
                        computerValue += 1;
                    } else {
                        computerValue += 11;
                    }
                }
                else {
                    computerValue += Integer.parseInt(rank);
                }
            }
        }
        while (computerValue < playerValue && computerValue < 21 && computerMax < 4) {
            computerCard[computerMax] = ranks[random.nextInt(ranks.length)] + " of " + suits[random.nextInt(suits.length)];
            if (computerCard[computerMax].toString().startsWith("Ace")) {
                if (computerValue + 11 > 21) {
                    computerCard[computerMax] = 1;
                } else {
                computerCard[computerMax] = 11;
            }}
            System.out.println("Computer hits and draws: " + computerCard[computerMax]);
            if (computerCard[computerMax] instanceof Integer) {
                computerValue += (Integer) computerCard[computerMax];
            } else {
                String rank = computerCard[computerMax].toString().split(" ")[0];
                if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")) {
                    computerValue += 10;
                }
                else if (rank.equals("Ace")) {
                    if (computerValue + 11 > 21) {
                        computerValue += 1;
                    } else {
                        computerValue += 11;
                    }
                }
                else {
                    computerValue += Integer.parseInt(rank);
                }
            }
            computerMax++;
        }
            System.out.println("Computer stands.");
        
        System.out.println(playerName + "'s total value: " + playerValue);
        System.out.println("Computer's total value: " + computerValue);
        if (playerValue > 21) {
            System.out.println(playerName + " busts! Computer wins!");
        }
        else if (computerValue > 21) {
            System.out.println("Computer busts! " + playerName + " wins!");
        }
        else if (playerValue > 21 && computerValue > 21) {
            System.out.println("Both players bust! It's a tie!");
        }
        else {
            if (playerValue > computerValue) {
                System.out.println(playerName + " wins!");
            } else if (playerValue < computerValue) {
                System.out.println("Computer wins!");
            } else {
            System.out.println("It's a tie!");
        }
    }
        scanner.close();
    }

    private static void hit() {
        if (playerMax < 4) {
            playerCard[playerMax] = ranks[random.nextInt(ranks.length)] + " of " + suits[random.nextInt(suits.length)];
            System.out.println("You drew: " + playerCard[playerMax]);
            if (playerCard[playerMax].toString().startsWith("Ace")) {
                System.out.println("You have an Ace! Do you want to count it as 1 or 11? (1/11)");
                String choice = scanner.nextLine();
                if (choice.equals("1")) {
                    playerCard[playerMax] = 1;
                } else {
                    playerCard[playerMax] = 11;
                }
            }
            playerMax++;
        } else {
            System.out.println("You cannot hit anymore!");
        }
    }
  
}
