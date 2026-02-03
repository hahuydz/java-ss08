package studentmanagementsystem;

import java.util.Scanner;

public class StudentManager {
	private Student[] students = new Student[100];
	private int count = 0;

	public boolean addStudent(Student s) {
		if (findById(s.getId()) != null) {
			System.out.println("Mã sinh viên đã tồn tại");
			return false;
		}
		students[count++] = s;
		System.out.println("Thêm sinh viên thành công");
		return true;
	}

	public void displayAll() {
		if (count == 0) {
			System.out.println("Danh sách rỗng");
			return;
		}
		System.out.printf("%-10s %-20s %-5s %-8s %-5s %-10s%n",
				"Mã SV", "Họ tên", "Tuổi", "GT", "ĐTB", "Xếp loại");
		for (int i = 0; i < count; i++) {
			System.out.println(students[i]);
		}
	}

	public Student findById(String id) {
		for (int i = 0; i < count; i++) {
			if (students[i].getId().equalsIgnoreCase(id)) {
				return students[i];
			}
		}
		return null;
	}

	public void search(String keyword) {
		boolean found = false;
		for (int i = 0; i < count; i++) {
			if (students[i].getId().equalsIgnoreCase(keyword)
					    || students[i].getName().toLowerCase().contains(keyword.toLowerCase())) {
				System.out.println(students[i]);
				found = true;
			}
		}
		if (!found) System.out.println("Không tìm thấy sinh viên");
	}

	public void updateStudent(String id, Scanner sc) {
		Student s = findById(id);
		if (s == null) {
			System.out.println("Không tìm thấy sinh viên");
			return;
		}
		System.out.print("Tên mới: "); s.setName(sc.nextLine());
		System.out.print("Tuổi mới: "); s.setAge(Integer.parseInt(sc.nextLine()));
		System.out.print("Điểm Toán: "); s.setMathScore(Double.parseDouble(sc.nextLine()));
		System.out.print("Điểm Lý: "); s.setPhysicsScore(Double.parseDouble(sc.nextLine()));
		System.out.print("Điểm Hóa: "); s.setChemistryScore(Double.parseDouble(sc.nextLine()));
		System.out.println("Cập nhật thành công");
	}

	public boolean deleteStudent(String id) {
		for (int i = 0; i < count; i++) {
			if (students[i].getId().equalsIgnoreCase(id)) {
				for (int j = i; j < count - 1; j++) {
					students[j] = students[j + 1];
				}
				students[--count] = null;
				System.out.println("Đã xóa sinh viên");
				return true;
			}
		}
		System.out.println("Không tìm thấy sinh viên");
		return false;
	}

	public void showAverageAndRank(String id) {
		Student s = findById(id);
		if (s == null) {
			System.out.println("Không tìm thấy sinh viên");
			return;
		}
		System.out.println("Điểm TB: " + s.getAverageScore());
		System.out.println("Xếp loại: " + s.getRank());
	}

	public void sortByAverageDesc() {
		for (int i = 0; i < count - 1; i++) {
			for (int j = 0; j < count - i - 1; j++) {
				if (students[j].getAverageScore() < students[j + 1].getAverageScore()) {
					Student tmp = students[j];
					students[j] = students[j + 1];
					students[j + 1] = tmp;
				}
			}
		}
		System.out.println("Đã sắp xếp theo điểm TB giảm dần");
	}

	public void sortByNameAZ() {
		for (int i = 0; i < count - 1; i++) {
			int min = i;
			for (int j = i + 1; j < count; j++) {
				if (students[j].getName().compareToIgnoreCase(students[min].getName()) < 0) {
					min = j;
				}
			}
			Student tmp = students[i];
			students[i] = students[min];
			students[min] = tmp;
		}
		System.out.println("Đã sắp xếp theo tên A-Z");
	}

	public void statistic() {
		int gioi = 0, kha = 0, tb = 0, yeu = 0;
		Student max = students[0];
		Student min = students[0];
		double total = 0;

		for (int i = 0; i < count; i++) {
			Student s = students[i];
			total += s.getAverageScore();
			switch (s.getRank()) {
				case "Giỏi": gioi++; break;
				case "Khá": kha++; break;
				case "Trung bình": tb++; break;
				default: yeu++;
			}
			if (s.getAverageScore() > max.getAverageScore()) max = s;
			if (s.getAverageScore() < min.getAverageScore()) min = s;
		}

		System.out.println("Giỏi: " + gioi);
		System.out.println("Khá: " + kha);
		System.out.println("Trung bình: " + tb);
		System.out.println("Yếu: " + yeu);
		System.out.println("Điểm TB chung: " + (total / count));
		System.out.println("SV cao điểm nhất: " + max.getName());
		System.out.println("SV thấp điểm nhất: " + min.getName());
	}
}