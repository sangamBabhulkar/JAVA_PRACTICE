package pojo;

public class Student {
	private int stuid;
	private String name;
	private String addr;
	private double salary;
	private String deptid;
	
		public Student(int stuid, String name, String addr, double salary, String deptid) {
		super();
		this.stuid = stuid;
		this.name = name;
		this.addr = addr;
		this.salary = salary;
		this.deptid = deptid;
	}
		
		@Override
		public String toString() {
			return "Student [stuid=" + stuid + ", name=" + name + ", addr=" + addr + ", salary=" + salary + ", deptid="
					+ deptid + "]";
		}
		public int getStuid() {
			return stuid;
		}
		public void setStuid(int stuid) {
			this.stuid = stuid;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getAddr() {
			return addr;
		}
		public void setAddr(String addr) {
			this.addr = addr;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public String getDeptid() {
			return deptid;
		}
		public void setDeptid(String deptid) {
			this.deptid = deptid;
		}
		
}
