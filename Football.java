// Abstract class
abstract class FootballPlayer {
    protected String name;
    protected int goals;
    private double monthlySalary;  // Confidential
    protected int matchesPlayed;

    // Constructor
    public FootballPlayer(String name, int goals, int matchesPlayed, double monthlySalary) {
        this.name = name;
        this.goals = goals;
        this.matchesPlayed = matchesPlayed;
        this.monthlySalary = monthlySalary;
    }

    // Getter for salary (if needed internally)
    protected double getMonthlySalary() {
        return monthlySalary;
    }

    // Abstract method
    public abstract double calculateGoalRate();

    // Method to display player details
    public void displayDetails(String league) {
        System.out.println("Name: " + name);
        System.out.println("League: " + league);
        System.out.println("Goals Scored: " + goals);
        System.out.println("Goal Rate: " + calculateGoalRate());
        System.out.println("-----------------------------");
    }
}

// Subclass for LaLiga
class LaLigaPlayer extends FootballPlayer {

    public LaLigaPlayer(String name, int goals, int matchesPlayed, double monthlySalary) {
        super(name, goals, matchesPlayed, monthlySalary);
    }

    @Override
    public double calculateGoalRate() {
        return (double) goals / matchesPlayed;
    }
}

// Subclass for Premier League
class PremierLeaguePlayer extends FootballPlayer {

    public PremierLeaguePlayer(String name, int goals, int matchesPlayed, double monthlySalary) {
        super(name, goals, matchesPlayed, monthlySalary);
    }

    @Override
    public double calculateGoalRate() {
        return (double) goals / matchesPlayed;
    }
}

// Main class
public class Football {
    public static void main(String[] args) {

        // Creating objects
        FootballPlayer messi = new LaLigaPlayer("Messi", 30, 35, 5000000);
        FootballPlayer ronaldo = new PremierLeaguePlayer("Ronaldo", 28, 33, 4500000);

        // Display details
        messi.displayDetails("LaLiga");
        ronaldo.displayDetails("Premier League");
    }
}