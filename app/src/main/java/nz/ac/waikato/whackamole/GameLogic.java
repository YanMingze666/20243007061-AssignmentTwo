package nz.ac.waikato.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Controls the rules and timing of one Whack-a-Mole round.
 *
 * <p>A {@link Handler} posts a task at a fixed interval to move the mole from
 * hole to hole without blocking the UI thread. A {@link CountDownTimer} runs
 * for {@link #GAME_DURATION} milliseconds and opens the score-entry screen when
 * the round is over.</p>
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;
    private boolean isGameRunning;
    private Context context;

    /**
     * Builds the board model and starts listening for taps on each hole.
     *
     * @param context         the Activity running the game
     * @param moleViews       the nine ImageViews in reading order
     * @param scoreText       TextView that displays the current score
     * @param timerText       TextView that displays the countdown
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            final Mole mole = new Mole(i, moleViews.get(i));
            mole.getImageView().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onMoleTapped(mole);
                }
            });
            moles.add(mole);
        }

        random = new Random();
        currentMoleIndex = -1;
        moleHandler = new Handler(Looper.getMainLooper());
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                hideMole();
                if (!moles.isEmpty()) {
                    showMole(random.nextInt(moles.size()));
                }
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
    }

    /**
     * Resets the score and starts both the countdown and the mole loop.
     */
    public void startGame() {
        if (isGameRunning) {
            return;
        }

        currentScore = 0;
        currentMoleIndex = -1;
        isGameRunning = true;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    /**
     * Stops the timers and the mole loop. Called when the game Activity is
     * destroyed so no task can outlive the game screen.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }

    /**
     * Starts the 30-second countdown. The remaining time is updated once per
     * second and the score-entry screen opens when the timer finishes.
     */
    public void startTimer() {
        timeRemaining = (int) (GAME_DURATION / 1000L);
        timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        gameTimer = new CountDownTimer(GAME_DURATION, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) Math.ceil(millisUntilFinished / 1000.0);
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
                isGameRunning = false;
                stopMoleLoop();
                hideMole();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
                if (!(context instanceof Activity)) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                }
                context.startActivity(intent);
            }
        }.start();
    }

    /**
     * Starts the repeating mole task.
     */
    private void startMoleLoop() {
        stopMoleLoop();
        moleHandler.post(moleRunnable);
    }

    /**
     * Removes any pending mole task.
     */
    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    /**
     * Shows the mole in the requested hole.
     *
     * @param index the hole to use, from 0 to 8
     */
    private void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }

        hideMole();
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    /**
     * Hides the currently displayed mole, if any.
     */
    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            moles.get(currentMoleIndex).setVisible(false);
        }
        currentMoleIndex = -1;
    }

    /**
     * Awards a point only when the tapped hole currently contains the mole.
     *
     * @param mole the tapped hole
     */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible()
                || mole.getIndex() != currentMoleIndex) {
            return;
        }

        currentScore++;
        updateScoreText();
        hideMole();
    }

    /**
     * Refreshes the score label.
     */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }
}
