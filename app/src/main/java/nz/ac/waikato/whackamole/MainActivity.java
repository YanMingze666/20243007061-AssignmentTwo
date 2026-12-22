package nz.ac.waikato.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * The home screen. It lets the player start a game or view the leaderboard.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        UiUtils.applySystemBarInsets(this, findViewById(R.id.main));
    }

    /**
     * Opens the game screen.
     *
     * @param view the clicked Play Game button
     */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Opens the leaderboard screen.
     *
     * @param view the clicked Leaderboard button
     */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
