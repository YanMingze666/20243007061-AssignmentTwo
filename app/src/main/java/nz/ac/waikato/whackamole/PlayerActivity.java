package nz.ac.waikato.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Collects the player's name and avatar after a round, then adds the result to
 * the shared leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_SCORE = "extra_score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        UiUtils.applySystemBarInsets(this, findViewById(R.id.player));

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
        rg_avatar.clearCheck();
    }

    /**
     * Validates the form, stores the result, and shows the leaderboard.
     *
     * @param view the clicked Submit button
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (TextUtils.isEmpty(playerName)) {
            et_playername.setError(getString(R.string.name_required));
            et_playername.requestFocus();
            return;
        }

        int selectedAvatarId = rg_avatar.getCheckedRadioButtonId();
        if (selectedAvatarId == -1) {
            Toast.makeText(this, R.string.avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarResource = getAvatarResource(selectedAvatarId);
        Drawable avatar = ContextCompat.getDrawable(this, avatarResource);
        if (avatar == null) {
            return;
        }

        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /**
     * Maps a radio button to the matching avatar image.
     *
     * @param selectedAvatarId the checked radio button's id
     * @return a drawable resource id
     */
    private int getAvatarResource(int selectedAvatarId) {
        if (selectedAvatarId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        } else if (selectedAvatarId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (selectedAvatarId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (selectedAvatarId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (selectedAvatarId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (selectedAvatarId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return R.drawable.img_grey_mole;
    }
}
