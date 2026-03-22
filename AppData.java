import java.util.ArrayList;
import java.util.List;

public class AppData {
    // List format: {name, email, password}
    public List<String[]> users = new ArrayList<>();
    // List format: {name, buyPrice, sellPrice, stock}
    public List<String[]> products = new ArrayList<>();
    // List format: {productName, quantity, totalAmount}
    public List<String[]> sales = new ArrayList<>();
    // List format: {description, amount, date}
    public List<String[]> expenses = new ArrayList<>();

    public AppData() {
        // Sample data to get you started
        users.add(new String[]{"Admin", "admin@mail.com", "1234"});
        products.add(new String[]{"Bread", "1.00", "1.50", "20"});
    }
}
