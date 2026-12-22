package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Hosts one 30-second Whack-a-Mole round.
 *
 * <p>The Activity supplies the views to {@link GameLogic}, which owns the
 * timer, the mole loop and the score.</p>
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        UiUtils.applySystemBarInsets(this, findViewById(R.id.game));

        final int[] moleViewIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int moleViewId : moleViewIds) {
            moleViews.add(findViewById(moleViewId));
        }

        TextView timerTextView = findViewById(R.id.tv_timer_text);
        TextView scoreTextView = findViewById(R.id.tv_score_text);
        gameLogic = new GameLogic(this, moleViews, scoreTextView, timerTextView);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            // The game may be closed with Back before the countdown finishes.
            gameLogic.stopGame();
        }
        super.onDestroy();
    }
}
