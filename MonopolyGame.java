package PROJECT;
import java.util.*;

class Player {
    String name;
    int position;
    int money;

    public Player(String name) {
        this.name = name;
        this.position = 0;
        this.money = 1500;
    }

    public void move(int steps, int boardSize) {
        position = (position + steps) % boardSize;
    }
}

class Property {
    String name;
    int price;
    Player owner;

    public Property(String name, int price) {
        this.name = name;
        this.price = price;
        this.owner = null;
    }
}

class Board {
    List<Property> properties;

    public Board() {
        properties = new ArrayList<>();
        properties.add(new Property("GO", 0));
        properties.add(new Property("Mediterranean Avenue", 60));
        properties.add(new Property("Baltic Avenue", 100));
        properties.add(new Property("Boardwalk", 400));
        properties.add(new Property("Park Place", 350));
    }
}

class Game {
    Board board;
    List<Player> players;
    Random dice;

    public Game(List<String> playerNames) {
        board = new Board();
        players = new ArrayList<>();
        dice = new Random();

        for (String name : playerNames) {
            players.add(new Player(name));
        }
    }

    public void playTurn(Player player) {
        int roll = dice.nextInt(6) + 1 + dice.nextInt(6) + 1; 
        player.move(roll, board.properties.size());
        Property landedProperty = board.properties.get(player.position);
        System.out.println(player.name + " rolled " + roll + " and landed on " + landedProperty.name);

        if (landedProperty.owner == null && landedProperty.price > 0 && player.money >= landedProperty.price) {
            player.money -= landedProperty.price;
            landedProperty.owner = player;
            System.out.println(player.name + " bought " + landedProperty.name + " for $" + landedProperty.price);
        } else if (landedProperty.owner != null && landedProperty.owner != player) {
            int rent = landedProperty.price / 10;
            player.money -= rent;
            landedProperty.owner.money += rent;
            System.out.println(player.name + " paid $" + rent + " rent to " + landedProperty.owner.name);
        }
    }

    public void startGame() {
        int turn = 0;
        while (true) {
            Player currentPlayer = players.get(turn % players.size());
            if (currentPlayer.money <= 0) {
                System.out.println(currentPlayer.name + " is bankrupt!");
                break;
            }
            playTurn(currentPlayer);
            turn++;
        }
    }
}

public class MonopolyGame {
    public static void main(String[] args) {
        List<String> playerNames = Arrays.asList("Alice", "Bob");
        Game game = new Game(playerNames);
        game.startGame();
    }
}
