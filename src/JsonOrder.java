import java.math.BigDecimal;
import java.util.List;

public class JsonOrder {
    public String id;
    public BigDecimal total_price;
    public int total_lines;
    public List<OrderLine> order_lines;

    public JsonOrder(OrderHeader header, List<OrderLine> lines) {
        this.id = header.id();
        this.total_price = header.total_price();
        this.total_lines = header.total_lines();
        this.order_lines = lines;
    }
}