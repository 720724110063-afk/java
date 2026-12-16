import java.util.Arrays;
import java.util.comparator;
public class Case-Insensitive{
    String[] players = {
        "Dhinesh", "Gokul". "Yuvaraj", "Akash"
    };
    int[] scores = {
        99, 96, 89,, 91
    };
    Integer[] indexes = {0, 1, 2, 3};
    Arrays.sort(indexes, (a,b) ->{
        int scoreCompare = Integer.compare(scores[b], scores[a]);
        if (scoreCompare != 0) {
            return scoreCompare;
        }
        return players[a].compareToIgnoreCase(players[b]);
    });
    System.out.println("Leaderboard:");
    for (int i : indexes) {
        System.out.println(players[i]+ " - "+ scores[i]);
    }
}
}