package beans;
import java.io.Serializable;
public class Student {
	
	private String name;
	private int age;
	private String branch;
	
	public Student() {}
	
	
	public String getName () {
		return name;
	}
	
	public void setName(String name) {
			this.name = name ;
	}
	
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age ;
	}
	
	
	public String getBranch() {
			return branch;
	}
	
	public void setBranch(String branch) {
		this.branch = branch;
	}
	
	
	
}
