import java.math.BigDecimal;

public record OrderLine (String description,
                         BigDecimal price
) {}
