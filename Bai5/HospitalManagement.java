package Bai5;

import java.util.*;

public class HospitalManagement {

    private static List<Patient> patients = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ BỆNH NHÂN =====");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách bệnh nhân");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    removePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }
    private static void addPatient() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        if (findPatientById(id) != null) {
            System.out.println("ID đã tồn tại! Không được trùng.");
            return;
        }

        System.out.print("Nhập họ tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = sc.nextLine();

        patients.add(new Patient(id, name, age, diagnosis));
        System.out.println("Tiếp nhận bệnh nhân thành công!");
    }
    private static void updateDiagnosis() {
        System.out.print("Nhập ID bệnh nhân: ");
        String id = sc.nextLine();

        Patient p = findPatientById(id);
        if (p == null) {
            System.out.println("Không tìm thấy bệnh nhân có ID: " + id);
            return;
        }

        System.out.print("Nhập chẩn đoán mới: ");
        String newDiagnosis = sc.nextLine();
        p.setDiagnosis(newDiagnosis);

        System.out.println("Cập nhật chẩn đoán thành công!");
    }
    private static void removePatient() {
        System.out.print("Nhập ID bệnh nhân cần xuất viện: ");
        String id = sc.nextLine();

        Patient p = findPatientById(id);
        if (p == null) {
            System.out.println("Không tìm thấy bệnh nhân có ID: " + id);
            return;
        }

        patients.remove(p);
        System.out.println("Đã xuất viện bệnh nhân ID: " + id);
    }
    private static void sortPatients() {
        patients.sort(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                if (p2.getAge() != p1.getAge()) {
                    return p2.getAge() - p1.getAge();
                }
                return p1.getFullName().compareToIgnoreCase(p2.getFullName());
            }
        });

        System.out.println("Danh sách sau khi sắp xếp:");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }
    private static Patient findPatientById(String id) {
        for (Patient p : patients) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
}