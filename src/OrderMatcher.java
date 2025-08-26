import java.math.BigDecimal;
import java.util.*;

public class OrderMatcher {

    // Map of "count-price" → list of line combinations
    private final Map<String, List<List<OrderLine>>> priceMap = new HashMap<>();

    // === Step 1: Generate all combinations of OrderLines up to size 10 ===
    public void generateCombinations(List<OrderLine> lines) {
        for (int k = 1; k <= 10; k++) {
            generateCombinationsHelper(lines, 0, k, new ArrayList<>());
        }
    }

    private void generateCombinationsHelper(List<OrderLine> lines,
                                            int start,
                                            int k,
                                            List<OrderLine> current) {
        if (current.size() == k) {
            BigDecimal sum = current.stream()
                    .map(OrderLine::price)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            String key = makeKey(k, sum);
            priceMap.computeIfAbsent(key, x -> new ArrayList<>())
                    .add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < lines.size(); i++) {
            current.add(lines.get(i));
            generateCombinationsHelper(lines, i + 1, k, current);
            current.remove(current.size() - 1);
        }
    }

    // === Step 2: Match OrderHeader to a valid combination of OrderLines ===
    public List<OrderLine> matchOrderHeader(OrderHeader header) {
        String key = makeKey(header.total_lines(), header.total_price());
        List<List<OrderLine>> combinations = priceMap.get(key);

        if (combinations != null && !combinations.isEmpty()) {
            return combinations.remove(0); // return and consume first match
        }

        return null; // no match found
    }

    // === Utility to make map key: "count-price" ===
    private String makeKey(int count, BigDecimal price) {
        return count + "-" + price.setScale(2, BigDecimal.ROUND_UNNECESSARY).toPlainString();
    }
}

