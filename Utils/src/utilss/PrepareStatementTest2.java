package utilss;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import static utilss.JDustils.getConnection;

public class PrepareStatementTest2 {

    private static final String sql = "insert into employee values(?,?,?,?)";

    public static void main(String args[]) {

        try (Scanner sc = new Scanner(System.in);
             Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.println("Enter how many records you want to insert ");
            int count = sc.nextInt();

            for (int i = 1; i <= count; i++) {
                System.out.println("Enter id");
                pst.setInt(1, sc.nextInt());

                System.out.println("Enter name");
                pst.setString(2, sc.next());

                System.out.println("Enter salary");
                pst.setFloat(3, sc.nextFloat());

                System.out.println("Enter job");
                pst.setString(4, sc.next());

                int result = pst.executeUpdate();

                System.out.println("Value of result is " + result);

                if (result == 0) {
                    System.out.println("Record not inserted");
                } else {
                    System.out.println("Record inserted");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
