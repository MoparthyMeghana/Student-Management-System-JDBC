import java.sql.SQLException;

import connection.Dbconnection;
import ui.LoginFrame;
import ui.RegistrationFrame;

public class Main {

	public static void main(String[] args) throws SQLException {
//		Dbconnection.getConnection();
//		new RegistrationFrame();
		new LoginFrame();
	}

}
