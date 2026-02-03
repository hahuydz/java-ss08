package studentmanagementsystem;
import java.util.Scanner;

public class MainApp {
	private static Scanner scanner = new Scanner(System.in);
	private static StudentManager manager = new StudentManager();

	public static void main(String[] args) {
		int choice;
		do {
			showMenu();
			choice = readInt("Chọn chức năng: ");
			switch (choice) {
				case 1:
					manager.addStudent(inputStudent());
					break;
				case 2:
					manager.displayAll();
					break;
				case 3:
					System.out.print("Nhập mã hoặc tên: ");
					manager.search(scanner.nextLine());
					break;
				case 4:
					System.out.print("Nhập mã SV cần cập nhật: ");
					manager.updateStudent(scanner.nextLine(), scanner);
					break;
				case 5:
					System.out.print("Nhập mã SV cần xóa: ");
					manager.deleteStudent(scanner.nextLine());
					break;
				case 6:
					System.out.print("Nhập mã SV: ");
					manager.showAverageAndRank(scanner.nextLine());
					break;
				case 7:
					sortMenu();
					break;
				case 8:
					manager.statistic();
					break;
				case 9:
					System.out.println("Thoát chương trình");
					break;
				default:
					System.out.println("Lựa chọn không hợp lệ");
			}
		} while (choice != 9);
	}

	private static void showMenu() {
		System.out.println("===== QUẢN LÝ SINH VIÊN =====");
		System.out.println("1. Thêm sinh viên mới");
		System.out.println("2. Hiển thị tất cả sinh viên");
		System.out.println("3. Tìm kiếm sinh viên");
		System.out.println("4. Cập nhật thông tin sinh viên");
		System.out.println("5. Xóa sinh viên");
		System.out.println("6. Tính điểm trung bình và xếp loại");
		System.out.println("7. Sắp xếp sinh viên");
		System.out.println("8. Thống kê");
		System.out.println("9. Thoát");
	}

	private static Student inputStudent() {
		System.out.print("Mã SV: ");
		String id = scanner.nextLine();
		System.out.print("Họ tên: ");
		String name = scanner.nextLine();
		int age = readInt("Tuổi: ");
		System.out.print("Giới tính: ");
		String gender = scanner.nextLine();
		double math = readDouble("Điểm Toán: ");
		double physics = readDouble("Điểm Lý: ");
		double chemistry = readDouble("Điểm Hóa: ");
		return new Student(id, name, age, gender, math, physics, chemistry);
	}

	private static void sortMenu() {
		System.out.println("1. Theo điểm TB giảm dần");
		System.out.println("2. Theo tên A-Z");
		int c = readInt("Chọn: ");
		if (c == 1) manager.sortByAverageDesc();
		else if (c == 2) manager.sortByNameAZ();
	}

	private static int readInt(String msg) {
		while (true) {
			try {
				System.out.print(msg);
				return Integer.parseInt(scanner.nextLine());
			} catch (Exception e) {
				System.out.println("Nhập số hợp lệ!");
			}
		}
	}

	private static double readDouble(String msg) {
		while (true) {
			try {
				System.out.print(msg);
				return Double.parseDouble(scanner.nextLine());
			} catch (Exception e) {
				System.out.println("Nhập số hợp lệ!");
			}
		}
	}
}
