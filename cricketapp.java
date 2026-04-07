import java.util.Scanner;

// Abstract Class
abstract class Player {
    protected int playerID;
    protected String name;
    protected String country;
    protected int[] scores;
    protected int scoreCount = 0;

    public Player(int playerID, String name, String country, int size) {
        this.playerID = playerID;
        this.name = name;
        this.country = country;
        this.scores = new int[size];
    }

    public int getPlayerID() { return playerID; }
    public String getName() { return name; }
    public String getCountry() { return country; }

    abstract void addScore(int score);
    abstract void printDetails();
}

// Bowler Subclass
class Bowler extends Player {
    public Bowler(int id, String name, String country, int[] initialScores) {
        super(id, name, country, 20);
        for (int s : initialScores) {
            addScore(s);
        }
    }

    @Override
    void addScore(int score) {
        if (scoreCount < scores.length) {
            scores[scoreCount++] = score;
        }
    }

    public int getTotalWickets() {
        int total = 0;
        for (int i = 0; i < scoreCount; i++) {
            total += scores[i];
        }
        return total;
    }

    @Override
    void printDetails() {
        System.out.println("ID: " + playerID + " | Name: " + name + " | Country: " + country + " | Wickets: " + getTotalWickets());
    }
}

// Batsman Subclass
class Batsman extends Player {
    public Batsman(int id, String name, String country, int size) {
        super(id, name, country, size);
    }

    @Override
    void addScore(int score) {
        if (scoreCount < scores.length) {
            scores[scoreCount++] = score;
        }
    }

    public int getTotalRuns() {
        int total = 0;
        for (int i = 0; i < scoreCount; i++) {
            total += scores[i];
        }
        return total;
    }

    @Override
    void printDetails() {
        System.out.println("ID: " + playerID + " | Name: " + name + " | Country: " + country + " | Runs: " + getTotalRuns());
    }
}

public class CricketApp {
    public static void main(String[] args) {
        // Create Batsmen (Example)
        Batsman b1 = new Batsman(10, "Virat Kohli", "India", 10);
        b1.addScore(50);
        b1.addScore(14); // Adding 14 as per requirement f

        // Create Bowlers with initial scores
        Bowler[] bowlers = new Bowler[5];
        bowlers[0] = new Bowler(1, "Muttiah Muralitharan", "Sri Lanka", new int[]{0, 10, 6, 8, 0, 1, 0, 2, 4, 0, 6});
        bowlers[1] = new Bowler(2, "Shane Warne", "Australia", new int[]{6, 0, 1, 0, 2, 0, 4, 10, 0, 6, 8});
        bowlers[2] = new Bowler(3, "Wanindu Hasaranga", "Sri Lanka", new int[]{0, 1, 0, 6, 8, 4, 2, 0, 6, 0, 10});
        bowlers[3] = new Bowler(4, "Glenn McGrath", "Australia", new int[]{4, 2, 6, 0, 10, 0, 1, 8, 6, 0, 0});
        bowlers[4] = new Bowler(5, "Dale Steyn", "South Africa", new int[]{0, 4, 0, 2, 1, 6, 10, 0, 8, 6, 0});

        // Print details of all
        System.out.println("--- All Players Details ---");
        b1.printDetails();
        for (Bowler b : bowlers) {
            b.printDetails();
        }

        // Find Bowler with highest Wickets
        Bowler topBowler = bowlers[0];
        for (Bowler b : bowlers) {
            if (b.getTotalWickets() > topBowler.getTotalWickets()) {
                topBowler = b;
            }
        }
        System.out.println("\nTop Bowler: " + topBowler.getName() + " with " + topBowler.getTotalWickets() + " wickets.");

        // Print players from Australia
        System.out.println("\n--- Australian Players ---");
        for (Bowler b : bowlers) {
            if (b.getCountry().equalsIgnoreCase("Australia")) {
                b.printDetails();
            }
        }
    }
}
