package nz.ac.waikato.whackamole;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Small shared UI helpers.
 */
final class UiUtils {

    private UiUtils() {
        // Utility class: do not instantiate.
    }

    /**
     * Keeps a screen's content clear of the status bar and navigation bar.
     *
     * <p>Recent versions of Android draw apps edge-to-edge, so a root view's
     * background is also visible behind the status bar. A scrim of the
     * assignment's purple is added behind the status bar so the white icons
     * remain readable. The root view is padded by the system-bar sizes so all
     * existing layouts stay responsive on different screen sizes and in
     * landscape.</p>
     *
     * @param activity the Activity displaying the root view
     * @param rootView the root view of the screen
     */
    static void applySystemBarInsets(Activity activity, View rootView) {
        WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);

        final ViewGroup contentView =
                (ViewGroup) activity.findViewById(android.R.id.content);
        final View statusBarScrim = new View(activity);
        statusBarScrim.setBackgroundColor(ContextCompat.getColor(activity, R.color.purple));
        statusBarScrim.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        final FrameLayout.LayoutParams scrimParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0);
        scrimParams.gravity = Gravity.TOP;
        contentView.addView(statusBarScrim, scrimParams);

        ViewCompat.setOnApplyWindowInsetsListener(rootView, (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);

            scrimParams.height = bars.top;
            statusBarScrim.setLayoutParams(scrimParams);
            return windowInsets;
        });
        ViewCompat.requestApplyInsets(rootView);
    }
}
