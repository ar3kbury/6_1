import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

    public void addStudent(Student student) throws IOException {
        if (findStudentByAlbumNumber(student.GetAlbumNumber()) != null) {
            throw new IllegalArgumentException("Student o takim numerze albumu już istnieje.");
        }
        var f = new FileWriter("db.txt", true);
        var b = new BufferedWriter(f);
        b.append(student.ToString());
        b.newLine();
        b.close();
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        try (var reader = new BufferedReader(new FileReader("db.txt"))) {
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
        var students = this.getStudents();
        for (Student current : students) {
            if (current.GetAlbumNumber().equals(albumNumber)) {
                return current;
            }
        }
        return null;
    }
}