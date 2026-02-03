package studentmanagementsystem;

public class Student {
	private String id;
	private String name;
	private int age;
	private String gender;
	private double mathScore;
	private double physicsScore;
	private double chemistryScore;
	private double averageScore;
	private String rank;

	public Student(String id, String name, int age, String gender,
	               double mathScore, double physicsScore, double chemistryScore) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.mathScore = mathScore;
		this.physicsScore = physicsScore;
		this.chemistryScore = chemistryScore;
		calculateAverageAndRank();
	}

	public void calculateAverageAndRank() {
		averageScore = (mathScore + physicsScore + chemistryScore) / 3;

		if (averageScore >= 8.0 && mathScore >= 6.5 && physicsScore >= 6.5 && chemistryScore >= 6.5) {
			rank = "Giỏi";
		} else if (averageScore >= 6.5 && mathScore >= 5 && physicsScore >= 5 && chemistryScore >= 5) {
			rank = "Khá";
		} else if (averageScore >= 5.0 && mathScore >= 3.5 && physicsScore >= 3.5 && chemistryScore >= 3.5) {
			rank = "Trung bình";
		} else {
			rank = "Yếu";
		}
	}

	public String getId() { return id; }
	public String getName() { return name; }
	public int getAge() { return age; }
	public String getGender() { return gender; }
	public double getMathScore() { return mathScore; }
	public double getPhysicsScore() { return physicsScore; }
	public double getChemistryScore() { return chemistryScore; }
	public double getAverageScore() { return averageScore; }
	public String getRank() { return rank; }

	public void setName(String name) { this.name = name; }
	public void setAge(int age) { this.age = age; }
	public void setGender(String gender) { this.gender = gender; }
	public void setMathScore(double mathScore) {
		this.mathScore = mathScore;
		calculateAverageAndRank();
	}
	public void setPhysicsScore(double physicsScore) {
		this.physicsScore = physicsScore;
		calculateAverageAndRank();
	}
	public void setChemistryScore(double chemistryScore) {
		this.chemistryScore = chemistryScore;
		calculateAverageAndRank();
	}

	@Override
	public String toString() {
		return String.format("%-10s %-20s %-5d %-8s %-5.2f %-10s",
				id, name, age, gender, averageScore, rank);
	}
}