import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class StudentDAO {
    public static void insertData(int studentId, String studentName, String emailid,long phone, int age,int courseidforstudents) {

        try {

            Connection conObj = DBConnection.establishConnection();

            String query = "insert into students values(?,?,?,?,?,?)";
            PreparedStatement stmt = conObj.prepareStatement(query);

            stmt.setInt(1, studentId);
            stmt.setString(2, studentName);
            stmt.setString(3, emailid);
            stmt.setLong(4, phone);
            stmt.setInt(5, age);
            stmt.setInt(6, courseidforstudents);


            int count = stmt.executeUpdate();

            System.out.println("insertion Successful");
            System.out.println(count + " : Rows Inserted");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void updateData(int id, int age) {
        try {

            Connection conObj = DBConnection.establishConnection();

            String query = "update students set age = ? where id = ?;";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, age);
            stmt.setInt(2, id);

            int count = stmt.executeUpdate();

            System.out.println("Updation Successful");
            System.out.println(count + " : Rows Updated");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void deleteData(int idDelete) {
        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "delete from students where id =?;";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, idDelete);

            int count = stmt.executeUpdate();

            System.out.println("Deletion  Successful");
            System.out.println(count + " : Rows Deleted");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void selectData(int selectId) {

        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "select * from students where id = ?;";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, selectId);

            ResultSet rs = stmt.executeQuery();



            while (rs.next()) {
                System.out.println(rs.getInt("id") + "  ");
                System.out.println(rs.getString("name") + "  ");
                System.out.println(rs.getString("course") + "  ");
                System.out.println(rs.getInt("age") + "  ");
            }

            System.out.println("Selection  Successful");

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
