package View;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JToolBar;
import javax.swing.JDesktopPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class frmMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmMain frame = new frmMain();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public frmMain() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 844, 501);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JDesktopPane desktopPane = new JDesktopPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);
		
		JToolBar toolBar = new JToolBar();
		contentPane.add(toolBar, BorderLayout.NORTH);
		
		JButton btnNovoContato = new JButton("Novo Contato");
		btnNovoContato.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				/*Faz com que o bntNovoContato execute a ação de abrir o frmCadastraContato*/
				frmCadastraContato frmContato = new frmCadastraContato();
				desktopPane.add(frmContato);
				frmContato.show();
			}
		});
		toolBar.add(btnNovoContato);
		
		JButton btnTodosContatos = new JButton("Ver Todos os Contatos");
		btnTodosContatos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				/*Faz com que o btnTodosContatos execute a ação de abrir o frmConsultaContato*/
				frmConsultaContato frmConsulta = new frmConsultaContato();
				desktopPane.add(frmConsulta);
				frmConsulta.show();
			}
		});
		toolBar.add(btnTodosContatos);
		
		
	}
}
