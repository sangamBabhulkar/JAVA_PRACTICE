package dao;

import java.sql.SQLException;

import pojo.Student;

public interface IEmployeeDAO {
		String addStudentDetails(Student e) throws SQLException;
}
