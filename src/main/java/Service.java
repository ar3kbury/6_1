import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Service {

    private static final String DB_FILE = "db.txt";

    public boolean albumNumberExists(String albumNumber) throws IOException {
        return findStudentByAlbumNumber(albumNumber) != null;
    }

    public void addStudent(Student student) throws IOException {
        if (albumNumberExists(student.GetAlbumNumber())) {
            throw new IllegalArgumentException("Student o numerze albumu " + student.GetAlbumNumber() + " już istnieje.");
        }
        try (var b = new BufferedWriter(new FileWriter(DB_FILE, true))) {
            b.write(student.ToString());
            b.newLine();
        }
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        try (var reader = new BufferedReader(new FileReader(DB_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    ret.add(Student.Parse(line));
                }
            }
        } catch (FileNotFoundException e) {
            return ret;
        }
        return ret;
    }

    public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
        for (Student current : getStudents()) {
            if (current.GetAlbumNumber().equals(albumNumber)) {
                return current;
            }
        }
        return null;
    }

    public boolean updateStudent(String albumNumber, Student updated) throws IOException {
        List<Student> students = new ArrayList<>(getStudents());
        boolean found = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).GetAlbumNumber().equals(albumNumber)) {
                students.set(i, updated);
                found = true;
                break;
            }
        }

        if (!found) {
            return false;
        }

        try (var writer = new BufferedWriter(new FileWriter(DB_FILE, false))) {
            for (Student s : students) {
                writer.write(s.ToString());
                writer.newLine();
            }
        }
        return true;
    }
}