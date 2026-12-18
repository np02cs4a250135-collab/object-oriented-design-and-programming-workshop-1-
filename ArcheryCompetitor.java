
package week3;

public class ArcheryCompetitor extends Competitor {

    private double score;

    public ArcheryCompetitor(int id, String name,
                             String country, double score) {

        super(id, name, country);
        this.score = score;
    }

    @Override
    public double getOverallScore() {
        return score;
    }

    public void practiceArchery() {
        System.out.println(name + " is practising archery.");
    }
}
