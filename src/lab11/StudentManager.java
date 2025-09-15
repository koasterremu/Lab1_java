package lab11;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StudentManager {

	public static void main(String[] args) {

		List<Student> students = new ArrayList<>();
		students.add(new Student("S001", "An Nguyen", 8.5));
		students.add(new Student("S002", "Binh Tran", 7.2));
		students.add(new Student("S003", "Chi Pham", 9.1));
		students.add(new Student("S004", "Dung Le", 6.8));

		System.out.println("=== All Students ===");
		printStudents(students);

		String searchId = "S003";
		System.out.println("\n=== Search Student by ID: " + searchId + " ===");
		Optional<Student> found = findById(students, searchId);
		if (found.isPresent()) {
			System.out.println("Found: " + found.get());
		} else {
			System.out.println("Not found!");
		}

		String removeId = "S002";
		System.out.println("\n=== Remove Student with ID: " + removeId + " ===");
		boolean removed = removeById(students, removeId);
		System.out.println(removed ? "Removed successfully." : "Remove failed.");
		printStudents(students);

		System.out.println("\n=== Sort by Grade (DESC) ===");
		students.sort(Comparator.comparingDouble(Student::getGrade).reversed());
		printStudents(students);
	}

	private static Optional<Student> findById(List<Student> list, String id) {
		for (Student s : list) {
			if (s.getId().equalsIgnoreCase(id))
				return Optional.of(s);
		}
		return Optional.empty();
	}

	private static boolean removeById(List<Student> list, String id) {
		return list.removeIf(s -> s.getId().equalsIgnoreCase(id));
	}

	private static void printStudents(List<Student> list) {
		if (list.isEmpty()) {
			System.out.println("(empty)");
			return;
		}
		for (Student s : list) {
			System.out.println(s);
		}
	}
}
