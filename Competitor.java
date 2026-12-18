
package week3;

public class Competitor {

    protected int id;
    protected String name;
    protected String country;

    public Competitor(int id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }

    public double getOverallScore() {
        return 0;
    }

    public String getFullDetails() {
        return "ID: " + id +
               ", Name: " + name +
               ", Country: " + country +
               ", Score: " + getOverallScore();
    }
}
