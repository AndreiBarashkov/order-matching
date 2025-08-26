import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {

    public static List<OrderHeader> loadHeaders(String fileName) {
        List<OrderHeader> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1) continue;
                String[] tokens = line.split(",", -1);

                try {
                    String orderId = tokens[0].trim();
                    String totalPrice = tokens[1].trim();
                    String totalLines = tokens[2].trim();

                    list.add(new OrderHeader(orderId,
                            BigDecimal.valueOf(Double.parseDouble(totalPrice)),
                            Integer.valueOf(totalLines)));
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {

                }
            }
        } catch (IOException e) {
        }
        return list;
    }

    public static List<OrderLine> loadLines(String fileName) {
        List<OrderLine> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1) continue;
                String[] tokens = line.split(",", -1);

                try {
                    String description = tokens[0].trim();
                    String price = tokens[1].trim();

                    list.add(new OrderLine(description,
                            BigDecimal.valueOf(Double.parseDouble(price))));
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {

                }
            }
        } catch (IOException e) {
        }
        return list;
    }
}
