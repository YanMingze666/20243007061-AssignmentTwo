package nz.ac.waikato.whackamole;

import android.graphics.drawable.Drawable;

/**
 * An immutable record of one player's result.
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * Creates a player result for the leaderboard.
     *
     * @param name   the name entered by the player
     * @param avatar the drawable selected by the player
     * @param score  the final score for the round
     */
    public Player(String name, Drawable avatar, int score) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
    }

    /**
     * @return the player's name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * @return the avatar drawable selected by the player
     */
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    /**
     * @return the player's final score
     */
    public int getPlayerScore() {
        return playerScore;
    }
}
