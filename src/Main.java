import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<OrderHeader> headers = CsvLoader.loadHeaders("order_headers.csv");
        List<OrderLine> lines = CsvLoader.loadLines("order_lines.csv");

        OrderMatcher matcher = new OrderMatcher();
        matcher.generateCombinations(lines);

        List<JsonOrder> jsonOrders = new ArrayList<>();

        for (OrderHeader header : headers) {
            List<OrderLine> matchedLines = matcher.matchOrderHeader(header);
            if (matchedLines != null) {
                jsonOrders.add(new JsonOrder(header, matchedLines));
                System.out.println("Matched " + header.id() + " with lines:");
                matchedLines.forEach(line ->
                        System.out.println("  " + line.description() + " — " + line.price()));
            } else {
                System.out.println("No match found for order " + header.id());
            }
        }
        generateJsonFile(jsonOrders, "matched_orders.json");
    }

    public static void generateJsonFile(List<JsonOrder> orders, String filename) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT); // pretty-print

        ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();

        try {
            writer.writeValue(new File(filename), orders);
            System.out.println("JSON written to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}