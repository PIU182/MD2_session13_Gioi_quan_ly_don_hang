import java.util.ArrayList;

public class OrderManager implements Manage<Order> {

    private ArrayList<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {
        orders.add(item);
    }

    @Override
    public void update(int index, Order item) {
        orders.set(index, item);
    }

    @Override
    public void delete(int index) {
        orders.remove(index);
    }

    @Override
    public void display() {

        if (orders.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (int i = 0; i < orders.size(); i++) {
            System.out.print((i + 1) + ". ");
            orders.get(i).showInfo();
        }

    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

}