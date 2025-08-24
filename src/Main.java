
    import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

// Import classes from their packages
import Model.Student;
import repository.StudentRepository;

    public class Main {
        public static void main(String[] args) {
            String url = "jdbc:mysql://localhost:3306/College"; //  DB name
            String user = "root"; // MySQL username
            String pass = "root123"; //  MySQL password

            try {
                // 1️ First , I will  connect to the database
                Connection con = DriverManager.getConnection(url, user, pass);
                System.out.println(" Connected to database!");

                // 2️  then , we will create repository object
                StudentRepository repo = new StudentRepository(con);

                // 3️ Let's  insert students into database
                Student s1 = new Student(1, "Alice", 20);
                Student s2 = new Student(2, "Bob", 22);
                repo.addStudent(s1);
                repo.addStudent(s2);
                System.out.println(" Students added!");

                // 4️  Do Fetch a student by ID
                Student fetched = repo.getStudentById(1);
                System.out.println("Fetched student: " + fetched);

                // 5️ Let's Fetch all students
                List<Student> allStudents = repo.getAllStudents();
                System.out.println("All students in DB:");
                for (Student s : allStudents) {
                    System.out.println(s);
                }

            } catch (Exception e) {
                System.out.println(" Something went wrong:");
                e.printStackTrace();
            }
        }
    }
