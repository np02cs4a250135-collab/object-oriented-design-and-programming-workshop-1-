
package week3;

public class ShootingCompetitor extends Competitor {

    private double score;

    public ShootingCompetitor(int id, String name,
                              String country, double score) {

        super(id, name, country);
        this.score = score;
    }

    @Override
    public double getOverallScore() {
        return score;
    }

    public void displayShootingEvent() {
        System.out.println(name + " participates in shooting.");
    }
}
