import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class JOINQueries
{

    public static void selectDatafromStudentsCourses() {

        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "select s.student_id,s.name,s.email,c.course_name from students s inner join courses c on s.course_id=c.course_id";

            PreparedStatement stmt = conObj.prepareStatement(query);


            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.print(rs.getInt("student_id") + "  ");
                System.out.print(rs.getString("name") + "  ");
                System.out.print(rs.getString("email") + "  ");
                System.out.println(rs.getString("course_name") + "  ");
            }
            System.out.println("Selection  Successful");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}