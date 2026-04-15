import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class BitcoinRate {

    // convert number to words (Indian style)
    static String numberToWords(int num) {
        String[] units = {"", "One", "Two", "Three", "Four", "Five", "Six",
                          "Seven", "Eight", "Nine", "Ten", "Eleven",
                          "Twelve", "Thirteen", "Fourteen", "Fifteen",
                          "Sixteen", "Seventeen", "Eighteen", "Nineteen"};

        String[] tens = {"", "", "Twenty", "Thirty", "Forty",
                         "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

        if (num == 0) return "Zero";

        String result = "";

        if (num >= 100000) {
            result += numberToWords(num / 100000) + " Lakh ";
            num %= 100000;
        }

        if (num >= 1000) {
            result += numberToWords(num / 1000) + " Thousand ";
            num %= 1000;
        }

        if (num >= 100) {
            result += numberToWords(num / 100) + " Hundred ";
            num %= 100;
        }

        if (num > 0) {
            if (num < 20)
                result += units[num];
            else
                result += tens[num / 10] + " " + units[num % 10];
        }

        return result.trim();
    }

    public static void main(String[] args) {
        try {
            String urlStr = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=inr";

            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String response = br.readLine();

            // extracting INR value manually
            int start = response.indexOf("inr") + 5;
            int end = response.indexOf("}", start);
            int inrValue = (int) Double.parseDouble(response.substring(start, end));

            System.out.println("INR Value: " + inrValue);
            System.out.println("In words: " + numberToWords(inrValue));

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}