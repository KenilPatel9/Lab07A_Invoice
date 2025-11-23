import java.util.ArrayList;

public class Invoice {
    private CustomerAddress customerAddress;
    private ArrayList<LineItem> items = new ArrayList<>();

    public Invoice(CustomerAddress address) {
        this.customerAddress = address;
    }

    public void addItem(LineItem item) {
        items.add(item);
    }

    public double getTotal() {
        return items.stream().mapToDouble(LineItem::getTotal).sum();
    }

    public ArrayList<LineItem> getItems() {
        return items;
    }

    public CustomerAddress getAddress() {
        return customerAddress;
    }
}
