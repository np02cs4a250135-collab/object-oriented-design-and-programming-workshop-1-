package week3;

public class AdvancedCompetitor extends ShreyaCompetitor {

    public AdvancedCompetitor(int id, Name name,
                              String country,
                              double s1, double s2,
                              double s3) {

        super(id, name, "Advanced", country, s1, s2, s3);
    }

    @Override
    public double getOverallScore() {
        return (getScore1() * 0.2)
             + (getScore2() * 0.3)
             + (getScore3() * 0.5);
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}
