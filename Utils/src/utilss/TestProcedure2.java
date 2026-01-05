package utilss;

import static utilss.JDustils.getConnection;

import java.sql.*;
import java.util.Scanner;

public class TestProcedure2 {
    public static void main(String[] args) {
    	String sql="{CALL get_employee1(?, ?)}";
		try(Scanner sc=new Scanner(System.in);
				Connection con=getConnection();	){
		CallableStatement cst=con.prepareCall(sql);
	
            // 3. Set IN parameter
            cst.setInt(1, 101);  // emp_id = 1

            // 4. Register OUT parameter
            cst.registerOutParameter(2, Types.VARCHAR);

            // 5. Execute
            cst.execute();

            // 6. Retrieve OUT parameter
            String employeeName = cst.getString(2);
            System.out.println("Employee Name: " + employeeName);

        } catch (SQLException e) {
            e.printStackTrace();
        } 
    }
}
