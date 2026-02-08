package WeekOne.PartThree.TryCatchCalisma;
import java.io.*;

public class TryCatchMain {


        public static void main(String[] args) {

            Course course = new Course("Fizik", 4);
            Student student = new Student("Burak", 22, course);

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student2.ser"))) {
                oos.writeObject(student);
                System.out.println("Student serialized.");
            } catch (IOException e) {
                e.printStackTrace();
            }


            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student2.ser"))) {
                Student readStudent = (Student) ois.readObject();
                System.out.println("Deserialized Student: " + readStudent);
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }




}
