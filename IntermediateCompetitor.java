
package week3;

public class IntermediateCompetitor extends ShreyaCompetitor {

    public IntermediateCompetitor(int id, Name name,
                                  String country,
                                  double s1, double s2,
                                  double s3) {

        super(id, name, "Intermediate", country, s1, s2, s3);
    }
    public double getOverallScore() {
        return (getScore1() * 0.3)
             + (getScore2() * 0.3)
             + (getScore3() * 0.4);
    }
}
