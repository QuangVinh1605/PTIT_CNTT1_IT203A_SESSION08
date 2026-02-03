import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student_Management manager = new Student_Management(100);
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên mới");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("5. Xóa sinh viên");
            System.out.println("7. Sắp xếp ĐTB");
            System.out.println("9. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine(); // Dọn dẹp bộ nhớ đệm

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã SV: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập họ tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập tuổi: ");
                    int ageInput = sc.nextInt(); // Đổi tên để tránh nhầm lẫn
                    sc.nextLine();
                    System.out.print("Giới tính: ");
                    String gender = sc.nextLine();
                    System.out.print("Điểm Toán: ");
                    double m = sc.nextDouble();
                    System.out.print("Điểm Lý: ");
                    double p = sc.nextDouble();
                    System.out.print("Điểm Hóa: ");
                    double c = sc.nextDouble();

                    student s = new student(id, name, ageInput, gender, m, p, c);
                    if (manager.addStudent(s)) {
                        System.out.println("=> Thêm thành công!");
                    } else {
                        System.out.println("=> Thêm thất bại (Mảng đầy)!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
                    System.out.printf("%-10s %-20s %-10s %-10s %-10s\n", "Mã SV", "Họ Tên", "Điểm TB", "Xếp Loại", "Tuổi");
                    for (int i = 0; i < manager.getCount(); i++) {
                        student st = manager.getList()[i];
                        // QUAN TRỌNG: Dùng st.getAge() thay vì biến age tự do
                        System.out.printf("%-10s %-20s %-10.2f %-10s %-10d\n",
                                st.getId(), st.getName(), st.getAverage(), st.getRank(), st.getAge());
                    }
                    break;

                case 5:
                    System.out.print("Nhập mã SV cần xóa: ");
                    String idDel = sc.nextLine();
                    if (manager.deleteStudent(idDel)) {
                        System.out.println("=> Đã xóa thành công!");
                    } else {
                        System.out.println("=> Không tìm thấy mã SV này!");
                    }
                    break;

                case 7:
                    manager.sortByAverageDesc();
                    System.out.println("=> Đã sắp xếp theo ĐTB giảm dần!");
                    break;
            }
        } while (choice != 9);
        sc.close();
    }
}