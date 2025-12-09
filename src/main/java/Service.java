import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }
  public int generateNextIndexNumber() throws IOException{
    Collection<Student> students = getStudents();
    int maxIndex = 0;

    if (students.isEmpty()){
      return 10000;
    }

    for(Student current :students){
      if(current.GetIndexNumber() > maxIndex){
        maxIndex = current.GetIndexNumber();
      }
    }
    return maxIndex + 1;
  }
  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }
  public Student findStudentByName(String name) {
    return null;
  }
}