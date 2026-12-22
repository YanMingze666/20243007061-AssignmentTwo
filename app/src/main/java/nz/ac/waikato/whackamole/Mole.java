package nz.ac.waikato.whackamole;

import android.widget.ImageView;

/**
 * Represents one mole hole on the game board.
 *
 * <p>The class owns the model state for the hole (whether a mole is currently
 * visible) and keeps the matching {@link ImageView} in sync with that state.</p>
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * Creates a mole that is initially hidden.
     *
     * @param index     position of this hole in the 3x3 board, from 0 to 8
     * @param imageView the ImageView that draws the hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    /**
     * @return the zero-based position of this hole on the board
     */
    public int getIndex() {
        return index;
    }

    /**
     * @return the ImageView that draws this hole
     */
    public ImageView getImageView() {
        return imageView;
    }

    /**
     * @return true when a mole is currently showing in this hole
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole in this hole.
     *
     * @param visible true to show the mole, false to show an empty hole
     */
    public void setVisible(boolean visible) {
        isVisible = visible;
        imageView.setImageResource(visible
                ? R.drawable.img_with_mole
                : R.drawable.img_without_mole);
        imageView.setContentDescription(imageView.getContext().getString(visible
                ? R.string.mole_visible_description
                : R.string.mole_hidden_description));
    }
}
