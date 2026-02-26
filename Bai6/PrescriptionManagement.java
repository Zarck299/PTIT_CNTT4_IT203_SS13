package Bai6;

import java.util.*;

public class PrescriptionManagement {

    private static List<Medicine> medicineList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU KÊ ĐƠN THUỐC =====");
            System.out.println("1. Thêm thuốc vào đơn");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc theo mã");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (< 50000)");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    removeMedicine();
                    break;
                case 4:
                    printInvoice();
                    break;
                case 5:
                    findCheapMedicine();
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }
    private static void addMedicine() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        Medicine m = findMedicineById(id);

        if (m != null) {
            System.out.print("Thuốc đã tồn tại. Nhập số lượng cần cộng thêm: ");
            int addQty = Integer.parseInt(sc.nextLine());
            m.setQuantity(m.getQuantity() + addQty);
            System.out.println("Đã cập nhật số lượng!");
        } else {
            System.out.print("Nhập tên thuốc: ");
            String name = sc.nextLine();
            System.out.print("Nhập đơn giá: ");
            double price = Double.parseDouble(sc.nextLine());
            System.out.print("Nhập số lượng: ");
            int qty = Integer.parseInt(sc.nextLine());

            medicineList.add(new Medicine(id, name, price, qty));
            System.out.println("Đã thêm thuốc vào đơn!");
        }
    }
    private static void updateQuantity() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        Medicine m = findMedicineById(id);
        if (m == null) {
            System.out.println("Không tìm thấy thuốc có mã: " + id);
            return;
        }

        System.out.print("Nhập số lượng mới: ");
        int newQty = Integer.parseInt(sc.nextLine());

        if (newQty == 0) {
            medicineList.remove(m);
            System.out.println("Đã xóa thuốc khỏi đơn vì số lượng = 0");
        } else {
            m.setQuantity(newQty);
            System.out.println("Đã cập nhật số lượng!");
        }
    }
    private static void removeMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        Medicine m = findMedicineById(id);
        if (m == null) {
            System.out.println("Không tìm thấy thuốc có mã: " + id);
            return;
        }

        medicineList.remove(m);
        System.out.println("Đã xóa thuốc khỏi đơn!");
    }
    private static void printInvoice() {
        if (medicineList.isEmpty()) {
            System.out.println("Đơn thuốc hiện đang trống!");
            return;
        }

        System.out.println("\n===== HÓA ĐƠN THUỐC =====");
        System.out.printf("%-10s %-15s %-12s %-10s %-12s\n",
                "Mã", "Tên thuốc", "Đơn giá", "Số lượng", "Thành tiền");

        double total = 0;
        for (Medicine m : medicineList) {
            System.out.println(m);
            total += m.getTotalPrice();
        }

        System.out.println("---------------------------------------------");
        System.out.printf("TỔNG TIỀN: %.0f VNĐ\n", total);
        medicineList.clear();
        System.out.println("Đã xóa danh sách thuốc để tạo đơn mới.");
    }
    private static void findCheapMedicine() {
        System.out.println("Các thuốc có đơn giá dưới 50.000 VNĐ:");

        boolean found = false;
        for (Medicine m : medicineList) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có thuốc nào dưới 50.000 VNĐ.");
        }
    }
    private static Medicine findMedicineById(String id) {
        for (Medicine m : medicineList) {
            if (m.getDrugId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }
}