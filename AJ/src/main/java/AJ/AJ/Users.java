package AJ.AJ;

public class Users {
	private Integer id;
	private String name;
	private String pwd;

	public Users() {

	}

	public Users(Integer id, String name, String pwd) {
		
		this.id=id;
		this.name=name;
		this.pwd=pwd;

	}

	public Integer getid() {
		return id;
	}

	public String getname() {
		return name;
	}

	public String getpwd() {
		return pwd;
	}

}
