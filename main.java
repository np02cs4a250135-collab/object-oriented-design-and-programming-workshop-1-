
package week3;

import java.util.ArrayList;

public class main {

    public static void main(String[] args) {

        System.out.println("QUESTION 1 AND 2");

        Name n1 = new Name("Shreya", "Tamang");

        ShreyaCompetitor c1 = new ShreyaCompetitor(
            101, n1, "Beginner", "Nepal",
            40, 70, 95
        );

        c1.displayDetails();

        c1.setCountry("India");
        c1.setLevel("Advanced");

        System.out.println("Updated Country: " + c1.getCountry());
        System.out.println("Updated Level: " + c1.getLevel());

        c1.setLevel("Expert");

        System.out.println();

        System.out.println("QUESTION 3");

        Name n2 = new Name("Ram", "Sharma");

        System.out.println("First Name: " + n2.getFirstName());
        System.out.println("Last Name: " + n2.getLastName());

        System.out.println();

        System.out.println("QUESTION 4 AND 5");

        ShreyaCompetitor beginner = new BeginnerCompetitor(
            102, new Name("Hari", "Thapa"),
            "Nepal", 50, 60, 70
        );

        ShreyaCompetitor intermediate = new IntermediateCompetitor(
            103, new Name("Sita", "Rai"),
            "Nepal", 60, 75, 80
        );

        ShreyaCompetitor advanced = new AdvancedCompetitor(
            104, new Name("John", "Smith"),
            "USA", 40, 70, 95
        );

        System.out.println("Beginner Score: " +
                           beginner.getOverallScore());

        System.out.println("Intermediate Score: " +
                           intermediate.getOverallScore());

        System.out.println("Advanced Score: " +
                           advanced.getOverallScore());

        System.out.println("Average Score: " +
                           c1.getOverallScore(40, 70, 95));

        System.out.println("Weighted Average: " +
                           c1.getOverallScore(40, 70, 95, "Advanced"));

        System.out.println();

        System.out.println("QUESTION 6");

        System.out.println("Final Competitor ID: " +
                           c1.getCompetitorID());

        System.out.println();

        System.out.println("QUESTION 7");

        CompetitionRules rules = new CompetitionRules();

        rules.displayRules();

        System.out.println();

        System.out.println("QUESTION 8");

        ShreyaCompetitor c2 = new AdvancedCompetitor(
            105, new Name("Amit", "Karki"),
            "Nepal", 50, 80, 90
        );

        System.out.println("Advanced Score: " +
                           c2.getOverallScore());

        System.out.println();

        System.out.println("QUESTION 9");

        Competitor a1 = new ArcheryCompetitor(
            201, "Alex", "Nepal", 85
        );

        System.out.println(a1.getOverallScore());

        System.out.println();

        System.out.println("QUESTION 10");

        Competitor a2 = new ArcheryCompetitor(
            202, "Ram", "Nepal", 90
        );

        Competitor e1 = new EsportsCompetitor(
            203, "John", "USA", "Valorant", 95
        );

        Competitor s1 = new ShootingCompetitor(
            204, "Hari", "India", 88
        );

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(a2);
        competitors.add(e1);
        competitors.add(s1);

        for (Competitor c : competitors) {
            System.out.println(c.getFullDetails());
        }

        System.out.println();

        System.out.println("QUESTION 11");

        ShreyaCompetitor c3 = new AdvancedCompetitor(
            106, new Name("Sam", "Lee"),
            "Nepal", 70, 80, 90
        );

        AdvancedCompetitor ac = (AdvancedCompetitor) c3;

        ac.extraTraining();

        System.out.println();

        System.out.println("QUESTION 12");

        for (Competitor c : competitors) {

            if (c instanceof ArcheryCompetitor) {

                ArcheryCompetitor ar =
                    (ArcheryCompetitor) c;

                ar.practiceArchery();

            } else if (c instanceof EsportsCompetitor) {

                EsportsCompetitor es =
                    (EsportsCompetitor) c;

                System.out.println(
                    "Game Played: " + es.getGamePlayed()
                );

            } else if (c instanceof ShootingCompetitor) {

                ShootingCompetitor sh =
                    (ShootingCompetitor) c;

                sh.displayShootingEvent();
            }
        }

        System.out.println();

        System.out.println("QUESTION 13");

        Competitor e2 = new EsportsCompetitor(
            205, "David", "USA", "Minecraft", 92
        );

        if (e2 instanceof EsportsCompetitor) {

            EsportsCompetitor esports =
                (EsportsCompetitor) e2;

            System.out.println(
                "Game Played: " + esports.getGamePlayed()
            );
        }

        System.out.println();

        System.out.println("QUESTION 14");

        Competitor a3 = new ArcheryCompetitor(
            206, "Peter", "Nepal", 80
        );

        try {

            EsportsCompetitor wrong =
                (EsportsCompetitor) a3;

            System.out.println(wrong.getGamePlayed());

        } catch (ClassCastException ex) {

            System.out.println(
                "Cannot cast ArcheryCompetitor into EsportsCompetitor."
            );
        }

        System.out.println();

        System.out.println("WORKSHOP COMPLETED");

    }
}

