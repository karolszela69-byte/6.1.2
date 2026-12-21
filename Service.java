import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class Service {

    private static final String DB_FILE = "db.txt";

    public void addStudent(Student student) throws IOException {
        if (findStudentByAlbumNumber(student.GetAlbumNumber()) != null) {
            throw new IllegalArgumentException("Student o numerze albumu " + student.GetAlbumNumber() + " już istnieje!");
        }
        FileWriter f = new FileWriter(DB_FILE, true);
        BufferedWriter b = new BufferedWriter(f);
        b.append(student.ToString());
        b.newLine();
        b.close();
    }

    public Collection<Student> getStudents() throws IOException {
        ArrayList<Student> ret = new ArrayList<Student>();
        File file = new File(DB_FILE);
        if (!file.exists()) {
            return ret;
        }
        FileReader f = new FileReader(file);
        BufferedReader reader = new BufferedReader(f);
        String line;
        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                ret.add(Student.Parse(line));
            }
        }
        reader.close();
        return ret;
    }

    public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
        Collection<Student> students = getStudents();
        for (Student current : students) {
            if (current.GetAlbumNumber().equalsIgnoreCase(albumNumber)) {
                return current;
            }
        }
        return null;
    }

    public boolean deleteStudentByAlbumNumber(String albumNumber) throws IOException {
        Collection<Student> students = getStudents();
        ArrayList<Student> updatedList = new ArrayList<Student>();
        boolean removed = false;

        for (Student current : students) {
            if (!removed && current.GetAlbumNumber().equalsIgnoreCase(albumNumber)) {
                removed = true;
                continue;
            }
            updatedList.add(current);
        }

        if (removed) {
            saveAllStudents(updatedList);
        }
        return removed;
    }

    public boolean updateStudentByAlbumNumber(String albumNumber, String newName, String newSurname, int newAge, String newBirthDate) throws IOException {
        Collection<Student> students = getStudents();
        boolean updated = false;

        for (Student current : students) {
            if (current.GetAlbumNumber().equalsIgnoreCase(albumNumber)) {
                current.SetName(newName);
                current.SetSurname(newSurname);
                current.SetAge(newAge);
                current.SetBirthDate(newBirthDate);
                updated = true;
                break;
            }
        }

        if (updated) {
            saveAllStudents(students);
        }
        return updated;
    }

    private void saveAllStudents(Collection<Student> students) throws IOException {
        FileWriter f = new FileWriter(DB_FILE, false);
        BufferedWriter b = new BufferedWriter(f);
        for (Student current : students) {
            b.write(current.ToString());
            b.newLine();
        }
        b.close();
    }
}
