package lab11;

public class Student {
	private String id;
	private String name;
	private double grade;

	public Student(String id, String name, double grade) {
		if (id == null || id.isBlank())
			throw new IllegalArgumentException("ID không hợp lệ.");
		if (name == null || name.isBlank())
			throw new IllegalArgumentException("Name không hợp lệ.");
		if (grade < 0 || grade > 10)
			throw new IllegalArgumentException("Grade phải trong [0,10].");
		this.id = id;
		this.name = name;
		this.grade = grade;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getGrade() {
		return grade;
	}

	public void setName(String name) {
		if (name == null || name.isBlank())
			throw new IllegalArgumentException("Name không hợp lệ.");
		this.name = name;
	}

	public void setGrade(double grade) {
		if (grade < 0 || grade > 10)
			throw new IllegalArgumentException("Grade phải trong [0,10].");
		this.grade = grade;
	}

	@Override
	public String toString() {
		return String.format("Student{id='%s', name='%s', grade=%.2f}", id, name, grade);
	}
}
