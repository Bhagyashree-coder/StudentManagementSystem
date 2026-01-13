import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class CourseDAO {
    public static void insertDataintoCourse(int courseId, String courseName, int courseDuration) {

        try {

            Connection conObj = DBConnection.establishConnection();

            String  query = "insert into courses values(?,?,?)";
            PreparedStatement stmt = conObj.prepareStatement(query);

            stmt.setInt(1, courseId);
            stmt.setString(2, courseName);
            stmt.setInt(3, courseDuration);
           ;

           int count = stmt.executeUpdate();

            System.out.println("insertion Successful");
            System.out.println(count + " : Rows Inserted");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void updateDatainCourse(int courseId, int courseDuration) {
        try {

            Connection conObj = DBConnection.establishConnection();

            String query = "update courses set duration = ? where course_id = ?;";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(2, courseDuration);
            stmt.setInt(2, courseId);


            int count = stmt.executeUpdate();

            System.out.println("Updation Successful");
            System.out.println(count + " : Rows Updated");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void deleteDatafromCourse(int courseId) {
        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "delete from courses where course_id =?;";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, courseId);

            int count = stmt.executeUpdate();

            System.out.println("Deletion  Successful");
            System.out.println(count + " : Rows Deleted");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void selectDatafromCourse(int courseId) {

        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "select * from courses where course_id = ?;";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, courseId);


            ResultSet rs = stmt.executeQuery();


            System.out.println("Selection  Successful");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + "  ");
                System.out.println(rs.getString("name") + "  ");
                System.out.println(rs.getString("course") + "  ");
                System.out.println(rs.getInt("age") + "  ");
            }

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

