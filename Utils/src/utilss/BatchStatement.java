package utilss;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import static utilss.JDustils.getConnection;

public class BatchStatement {
		public static void main(String args[]) throws SQLException
		{
			Connection con=null;
			try(Scanner sc = new Scanner(System.in)){
				try {
					con = getConnection();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				Statement st = con.createStatement();
				st.addBatch("insert into employee values(3,'patu',56895,'clerk')");
				st.addBatch("update employee set name='unknown' where id=101");
				st.addBatch("delete from employee where id=102");
				
				int result []=st.executeBatch();
				for(int i=1;i<result.length;i++) {
					System.out.println(result[i]);
				}
			}
		}
}
