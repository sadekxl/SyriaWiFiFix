package lab.sadek.syriawifi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/**
 * Runs a single, fixed, read-only Android diagnostic command.
 *
 * This reconstruction deliberately does not request root access and does
 * not execute caller-supplied shell input.
 */
public final class RootShell {
    private static final long TIMEOUT_SECONDS = 4L;

    private RootShell() {
        // Utility class.
    }

    public static Result getWifiCountryCode() {
        Process process = null;
        try {
            process = new ProcessBuilder("cmd", "wifi", "get-country-code")
                    .redirectErrorStream(true)
                    .start();

            if (!process.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                process.destroyForcibly();
                return new Result(false, "Diagnostic command timed out.");
            }

            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (output.length() > 0) output.append('\n');
                    output.append(line);
                }
            }

            int exitCode = process.exitValue();
            return new Result(exitCode == 0, output.toString().trim());
        } catch (IOException e) {
            return new Result(false, "Wi-Fi country-code diagnostic is unavailable: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new Result(false, "Diagnostic command was interrupted.");
        } finally {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }

    public static final class Result {
        public final boolean successful;
        public final String output;

        public Result(boolean successful, String output) {
            this.successful = successful;
            this.output = output == null ? "" : output;
        }
    }
}
