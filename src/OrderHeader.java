import java.math.BigDecimal;

public record OrderHeader (String id,
                           BigDecimal total_price,
                           Integer total_lines
) {}
