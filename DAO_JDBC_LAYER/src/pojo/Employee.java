package pojo;

import java.sql.Date;

public class Employee {
 
 private int empId ;
 private String name;
 private String address;
 private double salary;
 private String deptId;
 private Date  joinDate;
 
 public Employee(int empId, String name, String address, double salary, String deptId, Date joinDate) {
 super();
 this.empId = empId;
 this.name = name;
 this.address = address;
 this.salary = salary;
 this.deptId = deptId;
 this.joinDate = joinDate;
 }
 public Employee(int empId, String name, double salary, Date joinDate) {
     this.empId = empId;
     this.name = name;
     this.salary = salary;
     this.joinDate = joinDate;
 }

 public Employee(String name, String address, double salary, String deptid, Date  joinDate) {
	// TODO Auto-generated constructor stub
}
@Override
 public String toString() {
 return "Employee [empId=" + empId + ", name=" + name + ", address=" + address + ", salary=" + salary + ", deptId="
   + deptId + ", joinDate=" + joinDate + "]";
 }
 public int getEmpId() {
 return empId;
 }

 public String getName() {
 return name;
 }

 public String getAddress() {
 return address;
 }

 public double getSalary() {
 return salary;
 }

 public String getDeptId() {
 return deptId;
 }

 public void setJoinDate(Date joinDate) {
 this.joinDate = joinDate;
 }
 
 
}