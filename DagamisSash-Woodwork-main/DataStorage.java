import java.util.*;

public class DataStorage {
    public static List<Sale> Sales = new ArrayList<>();
    public static List<Item> Items = new ArrayList<>();

    public static int getTotalItems() {
        return Items.size();
    }

    public static int getTotalStocks() {
        return Items.stream().mapToInt(Item::getStock).sum();
    }

    public static double getTodaysSales() {
        Date today = new Date();
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(today);
        return Sales.stream()
                .filter(s -> {
                    Calendar cal2 = Calendar.getInstance();
                    cal2.setTime(s.getTime());
                    return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)
                            && cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
                })
                .mapToDouble(Sale::getTotal)
                .sum();
    }
}

class Sale {
    private Date time;
    private int orderNumber;
    private String itemName;
    private int quantity;
    private double total;

    public Sale(Date time, int orderNumber, String itemName, int quantity, double total) {
        this.time = time;
        this.orderNumber = orderNumber;
        this.itemName = itemName;
        this.quantity = quantity;
        this.total = total;
    }

    public Date getTime() { return time; }
    public int getOrderNumber() { return orderNumber; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
}

class Item {
    private String name;
    private String category;
    private double price;
    private int stock;

    public Item(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }
}
