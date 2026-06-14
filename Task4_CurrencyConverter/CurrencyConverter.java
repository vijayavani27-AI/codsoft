import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * CODSOFT Java Development Internship - Task 4: CURRENCY CONVERTER
 *
 * Lets the user pick a base and target currency, fetches real-time exchange rates
 * from a public API (https://open.er-api.com - no API key required), converts a
 * user-supplied amount, and displays the result.
 *
 * Notes:
 *  - Uses java.net.http.HttpClient (built into the JDK), so no external dependencies.
 *  - Performs lightweight JSON parsing for the single rate it needs, avoiding any
 *    third-party JSON libraries.
 *  - Requires an active internet connection to fetch live rates.
 */
public class CurrencyConverter {

    private static final String API_BASE = "https://open.er-api.com/v6/latest/";

    private final Scanner scanner;
    private final HttpClient httpClient;

    public CurrencyConverter() {
        this.scanner = new Scanner(System.in);
        this.httpClient = HttpClient.newHttpClient();
    }

    public static void main(String[] args) {
        new CurrencyConverter().run();
    }

    public void run() {
        System.out.println("==============================================");
        System.out.println("            CURRENCY CONVERTER                ");
        System.out.println("==============================================");
        System.out.println("Fetches real-time exchange rates (needs internet).");
        System.out.println("Use 3-letter ISO codes, e.g. USD, EUR, INR, GBP, JPY.\n");

        boolean again = true;
        while (again) {
            String base = readCurrencyCode("Enter base currency code: ");
            String target = readCurrencyCode("Enter target currency code: ");
            double amount = readPositiveDouble("Enter amount in " + base + ": ");

            try {
                double rate = fetchRate(base, target);
                double converted = amount * rate;
                System.out.println("\n----------------------------------------------");
                System.out.printf("Exchange rate: 1 %s = %.4f %s%n", base, rate, target);
                System.out.printf("%.2f %s = %.2f %s%n", amount, base, converted, target);
                System.out.println("----------------------------------------------");
            } catch (Exception e) {
                System.out.println("Could not complete conversion: " + e.getMessage());
            }

            again = askYesNo("\nConvert another amount? (y/n): ");
        }
        System.out.println("Thank you for using the Currency Converter. Goodbye!");
    }

    /**
     * Fetches the conversion rate from base to target currency using the public API.
     *
     * @return how many units of target currency equal 1 unit of base currency
     * @throws Exception if the request fails or the rate is unavailable
     */
    private double fetchRate(String base, String target) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_BASE + base))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IllegalStateException("API returned HTTP " + response.statusCode()
                    + ". Check the base currency code '" + base + "'.");
        }

        String body = response.body();

        // Verify the API reported success.
        String result = extractStringField(body, "result");
        if (result == null || !result.equals("success")) {
            throw new IllegalStateException("Invalid base currency code: " + base);
        }

        Double rate = extractRate(body, target);
        if (rate == null) {
            throw new IllegalStateException("Rate for currency '" + target + "' not found.");
        }
        return rate;
    }

    /**
     * Extracts a string field value (e.g. "result":"success") from raw JSON.
     */
    private String extractStringField(String json, String field) {
        String key = "\"" + field + "\"";
        int keyIndex = json.indexOf(key);
        if (keyIndex < 0) {
            return null;
        }
        int colon = json.indexOf(':', keyIndex + key.length());
        if (colon < 0) {
            return null;
        }
        int firstQuote = json.indexOf('"', colon + 1);
        if (firstQuote < 0) {
            return null;
        }
        int secondQuote = json.indexOf('"', firstQuote + 1);
        if (secondQuote < 0) {
            return null;
        }
        return json.substring(firstQuote + 1, secondQuote);
    }

    /**
     * Extracts the numeric rate for the target code from the "rates" object in the JSON.
     */
    private Double extractRate(String json, String targetCode) {
        int ratesIndex = json.indexOf("\"rates\"");
        if (ratesIndex < 0) {
            return null;
        }
        String key = "\"" + targetCode + "\"";
        int keyIndex = json.indexOf(key, ratesIndex);
        if (keyIndex < 0) {
            return null;
        }
        int colon = json.indexOf(':', keyIndex + key.length());
        if (colon < 0) {
            return null;
        }
        int i = colon + 1;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) {
            i++;
        }
        int start = i;
        while (i < json.length()
                && (Character.isDigit(json.charAt(i)) || json.charAt(i) == '.'
                    || json.charAt(i) == '-' || json.charAt(i) == 'e'
                    || json.charAt(i) == 'E' || json.charAt(i) == '+')) {
            i++;
        }
        try {
            return Double.parseDouble(json.substring(start, i));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // ---------- Input helpers with validation ----------

    private String readCurrencyCode(String prompt) {
        while (true) {
            System.out.print(prompt);
            String code = scanner.next().trim().toUpperCase();
            if (code.matches("[A-Z]{3}")) {
                return code;
            }
            System.out.println("Please enter a valid 3-letter currency code (e.g. USD).");
        }
    }

    private double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                if (value > 0) {
                    return value;
                }
                System.out.println("Amount must be greater than 0.");
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid amount.");
                scanner.next();
            }
        }
    }

    private boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.next().trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please answer with 'y' or 'n'.");
        }
    }
}
