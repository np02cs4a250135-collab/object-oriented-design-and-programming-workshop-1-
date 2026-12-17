package week3;
import java.util.ArrayList;
final class Name {
    private final String firstName;
    private final String lastName;

    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String toString() {
        return firstName + " " + lastName;
    }
}class ShreyaCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public ShreyaCompetitor(int competitorID, Name name,
                            String level, String country) {
        if (competitorID < 0) {
            throw new IllegalArgumentException(
                "Competitor ID cannot be negative."
            );
        }
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }
    public int getCompetitorID() {
        return competitorID;
    }
    public Name getName() {
        return name;
    }
    public String getLevel() {
        return level;
    }
    public String getCountry() {
        return country;
    }
    public void setName(Name name) {
        this.name = name;
    }
    public void setLevel(String level) {
        if (level == null) {
            throw new IllegalArgumentException(
                "Level cannot be null."
            );
        }
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException(
                "Invalid competitor level."
            );
        }
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public double getOverallScore() {
        return 0;
    }
    public double getOverallScore(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3;
    }
    public double getOverallScore(double[] scores) {
        if (scores == null || scores.length != 3) {
            throw new IllegalArgumentException(
                "Exactly three scores are required."
            );
        }
        double w1;
        double w2;
        double w3;

        if (level.equals("Beginner")) {
            w1 = 0.33;
            w2 = 0.33;
            w3 = 0.34;
        } else if (level.equals("Intermediate")) {
            w1 = 0.20;
            w2 = 0.30;
            w3 = 0.50;
        } else {
            w1 = 0.40;
            w2 = 0.35;
            w3 = 0.25;
        }

        return scores[0] * w1 +
               scores[1] * w2 +
               scores[2] * w3;
    }

    public void displayDetails() {
        System.out.println("ID: " + competitorID);
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
    }
}

class BeginnerCompetitor extends ShreyaCompetitor {
    public BeginnerCompetitor(int id, Name name, String country) {
        super(id, name, "Beginner", country);
    }

    
    public double getOverallScore() {
        return 40;
    }
}

class IntermediateCompetitor extends ShreyaCompetitor {
    public IntermediateCompetitor(int id, Name name, String country) {
        super(id, name, "Intermediate", country);
    }

    
    public double getOverallScore() {
        return 70;
    }
}

class AdvancedCompetitor extends ShreyaCompetitor {
    public AdvancedCompetitor(int id, Name name, String country) {
        super(id, name, "Advanced", country);
    }

    
    public double getOverallScore() {
        return 95;
    }

    public void extraTraining() {
        System.out.println("Advanced extra training.");
    }
}

class CompetitionRules {
    public final void displayRules() {
        System.out.println("Follow all competition rules.");
    }
}

class AdvancedRules extends CompetitionRules {
}

class Competitor {
    public double getOverallScore() {
        return 50;
    }

    public String getFullDetails() {
        return "Overall Score: " + getOverallScore();
    }
}

class ArcheryCompetitor extends Competitor {
    
    public double getOverallScore() {
        return 90;
    }

    public void practiceArchery() {
        System.out.println("Practicing Archery.");
    }
}

class EsportsCompetitor extends Competitor {
    
    public double getOverallScore() {
        return 85;
    }

    public String getGamePlayed() {
        return "Valorant";
    }
}

class ShootingCompetitor extends Competitor {
    
    public double getOverallScore() {
        return 88;
    }

    public void shootingPractice() {
        System.out.println("Practicing Shooting.");
    }
}

public class main {

    public static void main(String[] args) {

        Name n = new Name("Shreya", "Tamang");

        ShreyaCompetitor c1 =
            new ShreyaCompetitor(101, n, "Beginner", "Nepal");

        c1.displayDetails();

        c1.setCountry("India");
        c1.setLevel("Advanced");

        System.out.println("Updated Country: " + c1.getCountry());
        System.out.println("Updated Level: " + c1.getLevel());

        try {
            c1.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("First Name: " + n.getFirstName());
        System.out.println("Last Name: " + n.getLastName());

        ShreyaCompetitor beginner =
            new BeginnerCompetitor(102, n, "Nepal");

        ShreyaCompetitor intermediate =
            new IntermediateCompetitor(103, n, "Nepal");

        ShreyaCompetitor advanced =
            new AdvancedCompetitor(104, n, "Nepal");

        System.out.println("Beginner Score: " +
                           beginner.getOverallScore());

        System.out.println("Intermediate Score: " +
                           intermediate.getOverallScore());

        System.out.println("Advanced Score: " +
                           advanced.getOverallScore());

        ShreyaCompetitor c =
            new AdvancedCompetitor(105, n, "Nepal");

        System.out.println("Runtime Score: " +
                           c.getOverallScore());

        System.out.println("Average Score: " +
                           c.getOverallScore(80, 90, 100));

        double[] scores = {80, 90, 100};

        System.out.println("Weighted Average: " +
                           c.getOverallScore(scores));

        System.out.println("Final ID: " +
                           c.getCompetitorID());

        AdvancedRules rules = new AdvancedRules();
        rules.displayRules();

        ShreyaCompetitor upcast =
            new AdvancedCompetitor(106, n, "Nepal");

        System.out.println(upcast.getOverallScore());

        Competitor archery = new ArcheryCompetitor();

        System.out.println(archery.getOverallScore());
        ((ArcheryCompetitor) archery).practiceArchery();

        ArrayList<Competitor> competitors = new ArrayList<>();

        Competitor a = new ArcheryCompetitor();
        Competitor e = new EsportsCompetitor();
        Competitor s = new ShootingCompetitor();

        competitors.add(a);
        competitors.add(e);
        competitors.add(s);

        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());
        }

        AdvancedCompetitor ac = (AdvancedCompetitor) c;
        ac.extraTraining();

        for (Competitor competitor1 : competitors) {

            if (competitor1 instanceof ArcheryCompetitor) {

                ArcheryCompetitor ar =
                    (ArcheryCompetitor) competitor1;

                ar.practiceArchery();

            } else if (competitor1 instanceof EsportsCompetitor) {

                EsportsCompetitor es =
                    (EsportsCompetitor) competitor1;

                System.out.println(es.getGamePlayed());

            } else if (competitor1 instanceof ShootingCompetitor) {

                ShootingCompetitor sh =
                    (ShootingCompetitor) competitor1;

                sh.shootingPractice();
            }
        }

        Competitor esports = new EsportsCompetitor();

        if (esports instanceof EsportsCompetitor) {

            EsportsCompetitor game =
                (EsportsCompetitor) esports;

            System.out.println("Game Played: " +
                               game.getGamePlayed());
        }

        Competitor wrong = new ArcheryCompetitor();

        try {
            EsportsCompetitor incorrect =
                (EsportsCompetitor) wrong;

            System.out.println(incorrect.getGamePlayed());

        } catch (ClassCastException ex) {

            System.out.println("ClassCastException handled!");

            System.out.println(
                "ArcheryCompetitor cannot be converted " +
                "into EsportsCompetitor."
            );
        }
    }
}

