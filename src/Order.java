import java.util.ArrayList;
import java.util.List;

public class Order {
    private final Client client;
    private final List<MenuItem> menuItems;

    public Order(Client client) {
        this.client = client;
        this.menuItems = new ArrayList<>();
    }

    public void addItem(MenuItem menuItem) {
        this.menuItems.add(menuItem);
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public double getServiceTax() {
        // Entendi que a preferência da taxa é minha,
        // já que não tem algoritmo para selecionar na rúbrica.

        return getTotalNominal() * 0.1;
    }

    public double getTotalNominal() {

        double total = 0;
        for (MenuItem menuItem : menuItems) {
            total += menuItem.getPrice();
        }

        return total;
    }

    public double getTotal() {
        return getTotalNominal() + getServiceTax();
    }


}
