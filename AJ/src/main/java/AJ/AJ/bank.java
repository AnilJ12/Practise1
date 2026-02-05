package AJ.AJ;

class Constructor {

	private String name;
	private long phn;
	private int id;

	public Constructor() {
		name = "Sanju";

	}

	public Constructor(long phn) {
		this();
		this.phn = 99484949;
		id = 12;
	}

	public Constructor(int id, String name, long phn) {
		this(phn);
	
		this.id = id;
	}

	public String getname() {
		return name;
	}

	public long getphn() {
		return phn;
	}

	public int getid() {
		return id;
	}

}

public class bank {

	public static void main(String[] args) {

		Constructor c2 = new Constructor(1, "Anil", 888464748);

		/*
		 * Constructor c1 = new Constructor(); System.out.println(c1.getname());
		 * System.out.println(c1.getphn()); System.out.println(c1.getid());
		 */

		System.out.println(c2.getname());
		System.out.println(c2.getphn());
		System.out.println(c2.getid());

	}

}
