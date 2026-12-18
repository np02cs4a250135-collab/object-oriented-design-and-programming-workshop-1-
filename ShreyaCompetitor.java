package week3;
public class ShreyaCompetitor {

    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    private double score1;
    private double score2;
    private double score3;

    public ShreyaCompetitor(int competitorID, Name name,
                            String level, String country,
                            double score1, double score2,
                            double score3) {

        if (competitorID < 0) {
            throw new IllegalArgumentException(
                "ID cannot be negative");
        }

        this.competitorID = competitorID;
        this.name = name;
        this.country = country;

        setLevel(level);

        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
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

    public double getScore1() {
        return score1;
    }

    public double getScore2() {
        return score2;
    }

    public double getScore3() {
        return score3;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public void setLevel(String level) {
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {

            this.level = level;

        } else {
            System.out.println("Invalid competitor level.");
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return (score1 + score2 + score3) / 3;
    }

    public double getOverallScore(double s1,
                                  double s2,
                                  double s3) {

        return (s1 + s2 + s3) / 3;
    }

    public double getOverallScore(double s1,
                                  double s2,
                                  double s3,
                                  String level) {

        if (level.equals("Beginner")) {
            return (s1 + s2 + s3) / 3;
        }

        if (level.equals("Intermediate")) {
            return (s1 * 0.3) + (s2 * 0.3) + (s3 * 0.4);
        }

        if (level.equals("Advanced")) {
            return (s1 * 0.2) + (s2 * 0.3) + (s3 * 0.5);
        }

        return 0;
    }

    public void displayDetails() {
        System.out.println("ID: " + competitorID);
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
        System.out.println("Overall Score: " + getOverallScore());
    }
}
