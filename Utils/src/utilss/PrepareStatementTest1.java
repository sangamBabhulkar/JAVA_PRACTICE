package utilss;
import java.util.Scanner;
import static utilss.JDustils.getConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class PrepareStatementTest1 {

	public static void main(String[] args) {
		String sql="select empid,name,salary,join_date from my_emp  where deptid=? and join_date between ? and ?";
		try(Scanner sc=new Scanner(System.in);
			Connection con=getConnection();	
			PreparedStatement pst=con.prepareStatement(sql);
				
				
				){
			System.out.println("enter deptid, begin and end date(yr-mon-day) to fetch emp details");
			//set In params
			pst.setString(1, sc.next());
			pst.setDate(2,Date.valueOf(sc.next()));
			pst.setDate(3,Date.valueOf(sc.next()));
			
			try(ResultSet rs=pst.executeQuery()){
				while(rs.next()) {
				System.out.println("details"+rs.getInt(1)+rs.getString(2)+
				rs.getDouble(3)+rs.getDate(4));
				}
			}
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}
