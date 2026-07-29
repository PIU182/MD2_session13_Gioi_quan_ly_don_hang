public class Order {

    private String id;
    private String orderCode;
    private String customerName;

    public Order(String id, String orderCode, String customerName) {
        this.id = id;
        this.orderCode = orderCode;
        this.customerName = customerName;
    }

    public String getId() {
        return id;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void showInfo() {
        System.out.println("ID: " + id +
                ", Ma don hang: " + orderCode +
                ", Ten khach hang: " + customerName);
    }
}