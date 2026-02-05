package AJ.AJ;

public class UserBo {

	private Users[] getusers() {

		Users[] user = new Users[3];

		user[0] = new Users(1, "Anil", "tboku");

		user[1] = new Users(2, "Sanju", "anil");
		user[2] = new Users(3, "Rahul", "BCDEF");

		return user;

	}

	private String encryptPwd(String pwd) {
		String res = "";

		for (int i = 0; i < pwd.length(); i++) {
			res = res + (char) (pwd.charAt(i) + 1);
		}
		return res;
	}

	public boolean Validate(String name, String pwd) {

		Users[] users = getusers();

		for (int i = 0; i < users.length; i++) {
			String un = users[i].getname();
			String pw = users[i].getpwd();

			if (un.equals(name) && pw.equals(encryptPwd(pwd))) {
				return true;
			}

		}
		return false;

	}

}
