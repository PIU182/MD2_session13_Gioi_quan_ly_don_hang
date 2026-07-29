import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderManager manager = new OrderManager();

        while (true) {

            System.out.println("************** MENU QUAN LY DON HANG **************");
            System.out.println("1. Them don hang");
            System.out.println("2. Sua don hang");
            System.out.println("3. Xoa don hang");
            System.out.println("4. Hien thi danh sach don hang");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    String id;

                    do {
                        System.out.print("Nhap ID: ");
                        id = sc.nextLine();

                        if (id.trim().isEmpty()) {
                            System.out.println("Vui long khong de trong!");
                        }

                    } while (id.trim().isEmpty());

                    String orderCode;

                    do {
                        System.out.print("Nhap ma don hang: ");
                        orderCode = sc.nextLine();

                        if (orderCode.trim().isEmpty()) {
                            System.out.println("Vui long khong de trong!");
                        }

                    } while (orderCode.trim().isEmpty());

                    String customerName;

                    do {
                        System.out.print("Nhap ten khach hang: ");
                        customerName = sc.nextLine();

                        if (customerName.trim().isEmpty()) {
                            System.out.println("Vui long khong de trong!");
                        }

                    } while (customerName.trim().isEmpty());

                    manager.add(new Order(id, orderCode, customerName));

                    System.out.println("Them don hang thanh cong!");

                    break;

                case 2:

                    manager.display();

                    System.out.print("Nhap ID don hang can sua: ");
                    String updateId = sc.nextLine();

                    boolean foundUpdate = false;

                    for (int i = 0; i < manager.getOrders().size(); i++) {

                        if (manager.getOrders().get(i).getId().equals(updateId)) {

                            String newOrderCode;

                            do {
                                System.out.print("Nhap ma don hang moi: ");
                                newOrderCode = sc.nextLine();

                                if (newOrderCode.trim().isEmpty()) {
                                    System.out.println("Vui long khong de trong!");
                                }

                            } while (newOrderCode.trim().isEmpty());

                            String newCustomerName;

                            do {
                                System.out.print("Nhap ten khach hang moi: ");
                                newCustomerName = sc.nextLine();

                                if (newCustomerName.trim().isEmpty()) {
                                    System.out.println("Vui long khong de trong!");
                                }

                            } while (newCustomerName.trim().isEmpty());

                            manager.update(i,
                                    new Order(updateId, newOrderCode, newCustomerName));

                            System.out.println("Sua thanh cong!");

                            foundUpdate = true;

                            break;
                        }

                    }

                    if (!foundUpdate) {
                        System.out.println("Khong tim thay don hang!");
                    }

                    break;

                case 3:

                    manager.display();

                    System.out.print("Nhap ID don hang can xoa: ");
                    String deleteId = sc.nextLine();

                    boolean foundDelete = false;

                    for (int i = 0; i < manager.getOrders().size(); i++) {

                        if (manager.getOrders().get(i).getId().equals(deleteId)) {

                            manager.delete(i);

                            System.out.println("Xoa thanh cong!");

                            foundDelete = true;

                            break;
                        }

                    }

                    if (!foundDelete) {
                        System.out.println("Khong tim thay don hang!");
                    }

                    break;

                case 4:

                    manager.display();

                    break;

                case 5:

                    System.out.println("Thoat chuong trinh!");

                    return;

                default:

                    System.out.println("Lua chon khong hop le!");

            }

        }

    }

}