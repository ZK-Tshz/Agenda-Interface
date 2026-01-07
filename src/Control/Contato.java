package Control;

import Model._contato;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Contato {
	private PreparedStatement stmt = null;
	private Statement st;
	private ResultSet rs;
	private String sql;

	public Contato() {}
	
	/*Método para inserir um contato no Banco de Dados
	 * Chamado no método btnSalvar em frmCadastraContato*/
	public void InsereContato(_contato contato) {
		
		/*Instância da Classe DAO*/
		DAO database = new DAO();
		try {

			sql = "INSERT INTO contato (nome, telefone, endereco, complemento, cidade, estado) values (?,?,?,?,?,?)";
			stmt = database.abreConexao().prepareStatement(sql);

			stmt.setString(1, contato.get_nome());
			stmt.setString(2, contato.get_telefone());
			stmt.setString(3, contato.get_endereco());
			stmt.setString(4, contato.get_complemento());
			stmt.setString(5, contato.get_cidade());
			stmt.setString(6, contato.get_estado());

			stmt.executeUpdate();
		}
		catch(SQLException e1) {
			JOptionPane.showMessageDialog(null, e1.getMessage());
		}
		finally {
			database.fechaConexao();
		}
	}
	
	/*Método para consultar todos os contatos na tabela do Banco de Dados
	 * Chamado na Classe frmConsultaContato*/
	public DefaultTableModel ConsultaTodosDados() {
		DAO database = new DAO();
		try {
			sql = "SELECT * FROM contato";
			st = database.abreConexao().createStatement();
			rs = st.executeQuery(sql);

			DefaultTableModel tableModel = new DefaultTableModel();

			int columnCount = rs.getMetaData().getColumnCount();
			for(int i = 1; i<=columnCount; i++) {
				tableModel.addColumn(null);
			}
			while(rs.next()) {
				Object[] rowData = new Object[columnCount];
				for (int i=1; i<=columnCount; i++) {
					rowData[i-1]=rs.getObject(i);
				}
				tableModel.addRow(rowData);
			}

			return tableModel;
		}
		catch(SQLException e1) {
			JOptionPane.showMessageDialog(null, e1.getMessage());
			return null;
		}
		finally {
			database.fechaConexao();
		}
	}
	
	/*Tem a mesma função do método anterior, porém pelo Id
	 * Usado nos botões para melhor visualização e preticidade
	 * Chamado em frmCadastraContato*/
	public _contato ConsultaContatoById(int id) {
		_contato cont = new _contato();
		DAO database = new DAO();

		try {
			sql="SELECT * FROM contato WHERE id="+id;
			stmt = database.abreConexao().prepareStatement(sql);
			rs = stmt.executeQuery();
			rs.next();
			cont.set_id(Integer.parseInt(rs.getObject("id").toString()));
			cont.set_nome(rs.getObject("nome").toString());
			cont.set_telefone(rs.getObject("telefone").toString());
			cont.set_endereco(rs.getObject("endereco").toString());
			cont.set_complemento(rs.getObject("complemento").toString());
			cont.set_cidade(rs.getObject("cidade").toString());			
			cont.set_estado(rs.getObject("estado").toString());

			return cont;			
		}
		catch (SQLException ex) {
			ex.printStackTrace();
			return null;
		}
		finally {
			try {
				stmt.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			database.fechaConexao();
		}
	}
	
	/*Método para a navegação do programa, usado no bntUltimo
	 * Chamado em frmCadastraContato*/
	public int retornaUltimoId() {
		DAO database = new DAO();
		sql="SELECT MAX(id) FROM contato";
		try {
			stmt = database.abreConexao().prepareStatement(sql);
			rs = stmt.executeQuery();
			rs.next();
			if (rs.getObject(1) != null) {
				return Integer.parseInt(rs.getObject(1).toString());
			}
			else {
				return 0;
			}
		}
		catch (SQLException ex) {
			ex.printStackTrace();
			return 0;
		}
		finally {
			try {
				stmt.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	/*Método para a navegação do programa, usado no bntPrimeiro
	 * Chamado em frmCadastraContato*/
	public int retornaPrimeiroId() {
		DAO database = new DAO();
		sql="SELECT MIN(id) FROM contato";
		try {
			stmt = database.abreConexao().prepareStatement(sql);
			rs = stmt.executeQuery();
			rs.next();
			if (rs.getObject(1) != null) {
				return Integer.parseInt(rs.getObject(1).toString());
			}
			else {
				return 0;
			}
		}
		catch (SQLException ex) {
			ex.printStackTrace();
			return 0;
		}
		finally {
			try {
				stmt.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	/*Realiza a atualização de um contato já criado, usado no btnSalvar
	 * Chamado na Classe frmCadastraContato*/
	public void AtualizaContato(_contato contato) {
		DAO database = new DAO();
		try {
			sql = "UPDATE contato SET nome=?, telefone=?, endereco=?,"
					+ " complemento=?, cidade=?, estado=? WHERE id=?";
			stmt = database.abreConexao().prepareStatement(sql);

			stmt.setString(1, contato.get_nome());
			stmt.setString(2, contato.get_telefone());
			stmt.setString(3, contato.get_endereco());
			stmt.setString(4, contato.get_complemento());
			stmt.setString(5, contato.get_cidade());
			stmt.setString(6, contato.get_estado());
			stmt.setInt(7, contato.get_id());

			stmt.executeUpdate();
		}
		catch (SQLException e1) {
			JOptionPane.showMessageDialog(null, e1.getMessage());
		}
		finally {
			try {
				if(stmt != null) {
					stmt.close();
				}
				database.fechaConexao();
			} catch(SQLException ex) {
				ex.printStackTrace();
			}
		}
	}
	
	/*Realiza a função de excluir um contato, usado no btnDelete
	 * Chamado na Classe frmCadastraContato*/
	public void DeletaContato(_contato contato){
		DAO database = new DAO();

		try{
			sql = "DELETE FROM contato WHERE id = ?";
			stmt = database.abreConexao().prepareStatement(sql);
			stmt.setInt(1, contato.get_id());
			stmt.executeUpdate();

		}catch(SQLException e1){
			JOptionPane.showMessageDialog(null, e1.getMessage());

		}finally{

			try{
				if (stmt != null){
					stmt.close();
				}
				database.fechaConexao();
			}catch (SQLException ex){
				ex.printStackTrace();
			}
		}
	}

	/*Verifica se já existe um contato com o mesmo telefone, usado no btnSalvar
	 * Chamado na Classe frmCadastraContato*/
	public int ConsultaContatoTelefone(String Telefone) {
		DAO database = new DAO();

		try {
			sql="SELECT count(telefone) FROM contato WHERE Telefone = ?";
			stmt = database.abreConexao().prepareStatement(sql);
			stmt.setString(1, Telefone);
			rs = stmt.executeQuery();
			rs.next();
			int count = rs.getInt(1);
			return count > 0 ? 1 : 0;
		}
		catch (SQLException ex) {
			ex.printStackTrace();
			return 0;
		}
		finally {
			try {
				if (stmt != null) {
					stmt.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			database.fechaConexao();
		}
	}
	
	/*Atualiza um contato já criado, porém pelo telefone
	 * Usado no btnSalvar e chamado na Classe frmCadastraContato*/
	public void AtualizaContatoByTelefone(_contato contato) {
		DAO database = new DAO();
		try {
			sql = "UPDATE contato SET nome=?, endereco=?,"
					+ " complemento=?, cidade=?, estado=? WHERE telefone=?";
			stmt = database.abreConexao().prepareStatement(sql);

			stmt.setString(1, contato.get_nome());
			stmt.setString(2, contato.get_endereco());
			stmt.setString(3, contato.get_complemento());
			stmt.setString(4, contato.get_cidade());
			stmt.setString(5, contato.get_estado());
			stmt.setString(6, contato.get_telefone());
			
			stmt.executeUpdate();
		}
		catch (SQLException e1) {
			JOptionPane.showMessageDialog(null, e1.getMessage());
		}
		finally {
			try {
				if(stmt != null) {
					stmt.close();
				}
				database.fechaConexao();
			} catch(SQLException ex) {
				ex.printStackTrace();
			}
		}
	}
	
	/*Método para ajustar o Id caso um contato seja excluido*/
	public int AjustaId(int id) {
		DAO database = new DAO();
		
		try {
			sql="SELECT * FROM contato WHERE id > ?";
			stmt = database.abreConexao().prepareStatement(sql);
			stmt.setInt(1, id);
			rs = stmt.executeQuery();
			
			if(rs.next()) {
				rs.close();
				stmt.close();
				sql = "UPDATE contato SET id = id - 1 WHERE id > ?";
				stmt.setInt(1, id);
				stmt.executeUpdate();
				return 1;
			}else {
				return 0;
			}
		}
		catch (SQLException ex) {
			ex.printStackTrace();
			return 0;
		}
		finally {
			try {
				if (rs != null) rs.close();
	            if (stmt != null) stmt.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			database.fechaConexao();
		}
	}
}