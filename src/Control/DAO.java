package Control;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class DAO {

		private Connection conn;
		private String url;
		
		public DAO() {
			//url="jdbc:mysql://localhost:3307/agenda";
			url="jdbc:mysql://localhost:3306/agenda";
		}
		
		public Connection abreConexao() {
			
			try {
				Class.forName("com.mysql.jdbc.Driver");
				//conn = DriverManager.getConnection(url,"root","");
				conn = DriverManager.getConnection(url,"root","fitodb");
				Statement stmt = conn.createStatement();
				String SQL = "SELECT * FROM contato";
				stmt.execute(SQL);
				stmt.close();
				return conn;
			}
			catch(SQLException | ClassNotFoundException e) {
				e.printStackTrace();
				return null;
			}
		}
		public void fechaConexao() {
			try {
				if(conn != null && !conn.isClosed()) {
					conn.close();
					System.out.println("Conexão Fechada");
				}
			} catch(SQLException e) {
				e.printStackTrace();
			}
		}
}
