package nz.ac.waikato.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * A process-wide singleton that stores the five highest scores.
 *
 * <p>This is the design pattern required by the assignment. The constructor is
 * private, the class holds its own single instance, and all screens obtain that
 * instance through {@link #getInstance()} rather than creating new objects.</p>
 */
public class Leaderboard {

    /** Maximum number of players retained in the leaderboard. */
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private static Leaderboard leaderboardInstance;

    private final ArrayList<Player> leaderboard;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the one and only Leaderboard instance.
     *
     * @return the shared leaderboard
     */
    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player, sorts the list from highest to lowest score, and discards
     * anything below the top five.
     *
     * @param newPlayer the player result to add
     */
    public void updateLeaderboard(Player newPlayer) {
        if (newPlayer == null) {
            return;
        }

        leaderboard.add(newPlayer);
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * Returns a copy of the sorted leaderboard so callers cannot change the
     * singleton's internal list.
     *
     * @return the current top scores, highest first
     */
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
