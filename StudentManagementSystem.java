import java.io.*;
import java.util.*;

public class StudentManagementSystem {
    private Map<Integer, Student> students = new HashMap<>();
    private final String DATA_FILE = "students.dat";

    public StudentManagementSystem() {
        loadFromFile();
    }

    public boolean addStudent(Student s) {
        if (students.containsKey(s.getRollNumber())) return false;
        students.put(s.getRollNumber(), s);
        saveToFile();
        return true;
    }

    public boolean removeStudent(int roll) {
        if (students.remove(roll) != null) {
            saveToFile();
            return true;
        }
        return false;
    }

    public Student searchStudent(int roll) {
        return students.get(roll);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            students = (Map<Integer, Student>) ois.readObject();
        } catch (Exception e) {
            students = new HashMap<>();
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }
}
