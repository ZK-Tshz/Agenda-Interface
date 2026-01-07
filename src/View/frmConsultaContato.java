package View;
import java.awt.EventQueue;
import java.awt.Font;
import Control.Contato;

 /* esses dois foram importados para diminuir os erros.
 *  Porém, não estão nos slides*/
import java.awt.BorderLayout;
import javax.swing.*;

public class frmConsultaContato extends JInternalFrame{
	private JTable table;

	public static void main(String[]args) {
		EventQueue.invokeLater(new Runnable() {
			//metodo construtor, garante que as atualizações sejam feitas
			public void run() {
				try {
					frmConsultaContato frame = new frmConsultaContato();
					frame.setVisible(true);
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public frmConsultaContato() {
		
		//Utiliza o método ConsultaTodosDados()
		setResizable(true);
		setIconifiable(true);
		setClosable(true);
		setTitle("Consulta de Contatos");
		setBounds(100,100,799,349);
		getContentPane().setLayout(new BorderLayout(0,0));
		
		//Chama a classe Contato do pacote Control
		Contato c = new Contato();

		table = new JTable(c.ConsultaTodosDados());
		table.setFont(new Font("Arial", Font.PLAIN, 15));
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		getContentPane().add(table, BorderLayout.CENTER);

		SwingUtilities.invokeLater(()-> {table.doLayout();});
	}
}