
package week3;

public class BeginnerCompetitor extends ShreyaCompetitor {

    public BeginnerCompetitor(int id, Name name,
                              String country,
                              double s1, double s2,
                              double s3) {

        super(id, name, "Beginner", country, s1, s2, s3);
    }

  
    public double getOverallScore() {
        return (getScore1() + getScore2() + getScore3()) / 3;
    }
}
