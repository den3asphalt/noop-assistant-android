package io.github.den3asphalt.noopassistant;

import android.app.Activity;
import android.os.Bundle;

/**
 * Ultra-lightweight no-op digital assistant activity.
 *
 * <p>Uses {@code Theme.NoDisplay} so Android never allocates a window, inflates views,
 * or runs transition animations. Calls {@link #finish()} immediately inside {@link #onCreate}
 * to swallow accidental {@code ACTION_ASSIST} / {@code ACTION_VOICE_COMMAND} intents
 * (e.g. Bluetooth earphone HFP {@code AT+BVRA=1} triggers).
 */
public final class NoOpAssistActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish();
    }
}
