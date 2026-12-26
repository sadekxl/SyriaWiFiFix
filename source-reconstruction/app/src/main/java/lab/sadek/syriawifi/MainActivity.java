package lab.sadek.syriawifi;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Minimal read-only Wi-Fi country-code inspection screen.
 * This is a reconstruction scaffold, not the original source file.
 */
public final class MainActivity extends Activity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private TextView resultText;
    private Button refreshButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultText = findViewById(R.id.result_text);
        refreshButton = findViewById(R.id.refresh_button);
        refreshButton.setOnClickListener(view -> refreshCountryCode());

        refreshCountryCode();
    }

    private void refreshCountryCode() {
        refreshButton.setEnabled(false);
        resultText.setText(R.string.working);

        executor.execute(() -> {
            RootShell.Result result = RootShell.getWifiCountryCode();
            String code = WifiCountry.parse(result.output);
            String message;

            if (!result.successful) {
                message = result.output.isEmpty()
                        ? getString(R.string.diagnostic_unavailable)
                        : result.output;
            } else if (code != null) {
                message = getString(R.string.country_code_result, code);
            } else {
                message = result.output.isEmpty()
                        ? getString(R.string.country_code_unknown)
                        : result.output;
            }

            runOnUiThread(() -> {
                resultText.setText(message);
                refreshButton.setEnabled(true);
            });
        });
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }
}
