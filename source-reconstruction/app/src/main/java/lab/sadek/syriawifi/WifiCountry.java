package lab.sadek.syriawifi;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Parses a two-letter ISO country code from diagnostic output. */
public final class WifiCountry {
    private static final Pattern COUNTRY_CODE = Pattern.compile("\\b([A-Za-z]{2})\\b");

    private WifiCountry() {
        // Utility class.
    }

    public static String parse(String diagnosticOutput) {
        if (diagnosticOutput == null || diagnosticOutput.trim().isEmpty()) {
            return null;
        }

        Matcher matcher = COUNTRY_CODE.matcher(diagnosticOutput);
        while (matcher.find()) {
            String candidate = matcher.group(1).toUpperCase(Locale.ROOT);
            if (!"NO".equals(candidate) && !"NA".equals(candidate)) {
                return candidate;
            }
        }
        return null;
    }

    public static boolean isValid(String countryCode) {
        return countryCode != null && countryCode.matches("[A-Za-z]{2}");
    }
}
