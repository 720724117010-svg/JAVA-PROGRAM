import java.util.*;

class Program2 {
    static void rankPlayers(String[] players, int[] scores) {
        Integer[] index = new Integer[players.length];

        for (int i = 0; i < index.length; i++)
            index[i] = i;

        Arrays.sort(index, (a, b) -> {
            int result = Integer.compare(scores[b], scores[a]);
            if (result == 0)
                return players[a].compareToIgnoreCase(players[b]);
            return result;
        });

        for (int i : index)
            System.out.println(players[i] + " " + scores[i]);
    }

    public static void main(String[] args) {
        String[] p = {"Ram", "alex", "John"};
        int[] s = {80, 90, 90};

        rankPlayers(p, s);
    }
}