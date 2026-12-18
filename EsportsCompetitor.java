
package week3;

public class EsportsCompetitor extends Competitor {

    private String gamePlayed;
    private double score;

    public EsportsCompetitor(int id, String name,
                             String country,
                             String gamePlayed,
                             double score) {

        super(id, name, country);
        this.gamePlayed = gamePlayed;
        this.score = score;
    }

    @Override
    public double getOverallScore() {
        return score;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }
}
