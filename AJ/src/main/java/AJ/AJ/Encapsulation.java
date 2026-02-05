package AJ.AJ;

class BankAccount {

	private int balance;
	int ph_no;
	String name;

	public void set(int balance, int ph_no, String name) {

		if (balance > 0) {
			this.balance = balance;
		} else {
			System.out.println("value is invalid");
		}

		this.ph_no = ph_no;
		this.name = name;
	}

	public int getbalnce() {
		return balance;
	}

	public int getph() {
		return ph_no;
	}

	public String getname() {
		return name;
	}

}

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount act = new BankAccount();
		BankAccount act2=new BankAccount();
		// act.balance=10001;
		// System.out.println(act.balance);
		act.set(10004, 888343536, "Anil");
		// System.out.println(act.get());

		System.out.println(act.getbalnce());
		System.out.println(act.getph());
		System.out.println(act.getname());
		
		
		
		
		act2.set(10005, 99999, "sunil");
		// System.out.println(act.get());

		System.out.println(act2.getbalnce());
		System.out.println(act2.getph());
		System.out.println(act2.getname());
		
		

	}

}
