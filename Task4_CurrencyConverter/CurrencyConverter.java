import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class CurrencyConverter {

    private static final String API_URL = "https://open.er-api.com/v6/latest/";

    private final Scanner scanner;
    private final HttpClient client;

    public CurrencyConverter() {
        scanner = new Scanner(System.in);
        client = HttpClient.newHttpClient();
    }

    public void start() {
        System.out.println("===================================");
        System.out.println("      Currency Converter");
        System.out.println("===================================");

        String baseCurrency = readCurrency("Enter Base Currency (e.g., INR): ");
        String targetCurrency = readCurrency(
            "Enter Target Currency (e.g., USD): "
        );

        System.out.print("Enter Amount: ");

        double amount = scanner.nextDouble();

        try {
            double rate = getExchangeRate(baseCurrency, targetCurrency);

            double convertedAmount = amount * rate;

            System.out.printf(
                "%nExchange Rate: 1 %s = %.4f %s%n",
                baseCurrency,
                rate,
                targetCurrency
            );

            System.out.printf(
                "Converted Amount: %.2f %s%n",
                convertedAmount,
                targetCurrency
            );
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private String readCurrency(String message) {
        System.out.print(message);

        return scanner.next().toUpperCase();
    }

    private double getExchangeRate(String baseCurrency, String targetCurrency)
        throws IOException, InterruptedException {
        String url = API_URL + baseCurrency;

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build();

        HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch exchange rates.");
        }

        String body = response.body();

        String searchKey = "\"" + targetCurrency + "\":";

        int startIndex = body.indexOf(searchKey);

        if (startIndex == -1) {
            throw new RuntimeException("Currency not found.");
        }

        startIndex += searchKey.length();

        int endIndex = body.indexOf(",", startIndex);

        if (endIndex == -1) {
            endIndex = body.indexOf("}", startIndex);
        }

        String rate = body.substring(startIndex, endIndex);

        return Double.parseDouble(rate);
    }
}
