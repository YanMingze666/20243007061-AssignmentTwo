package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the five highest scores from the shared {@link Leaderboard}.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        UiUtils.applySystemBarInsets(this, findViewById(R.id.leaderboard));

        final int[] rowIds = {
                R.id.ll_leaderboard_row1, R.id.ll_leaderboard_row2,
                R.id.ll_leaderboard_row3, R.id.ll_leaderboard_row4,
                R.id.ll_leaderboard_row5
        };
        final int[] avatarIds = {
                R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };
        final int[] nameIds = {
                R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };
        final int[] scoreIds = {
                R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        for (int i = 0; i < rowIds.length; i++) {
            View row = findViewById(rowIds[i]);
            if (i < players.size()) {
                Player player = players.get(i);
                row.setVisibility(View.VISIBLE);
                ((ImageView) findViewById(avatarIds[i]))
                        .setImageDrawable(player.getPlayerAvatar());
                ((TextView) findViewById(nameIds[i])).setText(getString(
                        R.string.leaderboard_name_format, player.getPlayerName()));
                ((TextView) findViewById(scoreIds[i]))
                        .setText(String.valueOf(player.getPlayerScore()));
            } else {
                row.setVisibility(View.GONE);
            }
        }
    }
}
