package dao;

import java.sql.SQLException;

public interface IBankAccountDao {
	//add a method to transfer funds
	String transferFunds(int srcId,int dsetId,double amt) throws SQLException;
}
