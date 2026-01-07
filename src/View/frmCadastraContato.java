package View;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Control.Contato;
import Model._contato;

public class frmCadastraContato<ConsultaContatoTelefone> extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtId;
	private JTextField txtNome;
	private JTextField txtTelefone;
	private JTextField txtEndereco;
	private JLabel lblEndereo;
	private JTextField txtCidade;
	private JLabel lblCidade;
	private JTextField txtComplemento;
	private JLabel lblComplemento;
	private JTextField txtEstado;
	private JLabel lblEstado;
	private JButton btnPrimeiro;
	private JButton brnAnterior;
	private JButton btnProximo;
	private JButton btnUltimo;
	private JButton btnNovo;
	private JButton btnSalvar;
	private JButton btnDelete;
	public boolean clicouEmNovo = false;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmCadastraContato frame = new frmCadastraContato();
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
	public frmCadastraContato() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Cadastro de Contato");
		setBounds(100, 100, 574, 267);
		getContentPane().setLayout(null);

		txtId = new JTextField();
		txtId.setEnabled(true);
		txtId.setBounds(88, 11, 60, 20);
		getContentPane().add(txtId);
		txtId.setColumns(10);

		JLabel lblNewLabel = new JLabel("id");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel.setBounds(20, 12, 18, 14);
		getContentPane().add(lblNewLabel);

		txtNome = new JTextField();
		txtNome.setColumns(10);
		txtNome.setBounds(335, 11, 200, 20);
		getContentPane().add(txtNome);

		JLabel lblNome = new JLabel("Nome");
		lblNome.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNome.setBounds(233, 11, 39, 14);
		getContentPane().add(lblNome);

		txtTelefone = new JTextField();
		txtTelefone.setColumns(10);
		txtTelefone.setBounds(88, 47, 111, 20);
		getContentPane().add(txtTelefone);

		JLabel lblTelefone = new JLabel("Telefone");
		lblTelefone.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblTelefone.setBounds(20, 48, 70, 14);
		getContentPane().add(lblTelefone);

		txtEndereco = new JTextField();
		txtEndereco.setColumns(10);
		txtEndereco.setBounds(88, 84, 111, 20);
		getContentPane().add(txtEndereco);

		lblEndereo = new JLabel("Endereço");
		lblEndereo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblEndereo.setBounds(20, 85, 70, 19);
		getContentPane().add(lblEndereo);

		txtCidade = new JTextField();
		txtCidade.setColumns(10);
		txtCidade.setBounds(88, 123, 111, 20);
		getContentPane().add(txtCidade);

		lblCidade = new JLabel("Cidade");
		lblCidade.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblCidade.setBounds(20, 124, 70, 14);
		getContentPane().add(lblCidade);

		txtComplemento = new JTextField();
		txtComplemento.setColumns(10);
		txtComplemento.setBounds(335, 47, 200, 20);
		getContentPane().add(txtComplemento);

		lblComplemento = new JLabel("Complemento");
		lblComplemento.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblComplemento.setBounds(233, 46, 98, 19);
		getContentPane().add(lblComplemento);

		txtEstado = new JTextField();
		txtEstado.setColumns(10);
		txtEstado.setBounds(335, 84, 200, 20);
		getContentPane().add(txtEstado);

		lblEstado = new JLabel("Estado");
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblEstado.setBounds(233, 85, 70, 14);
		getContentPane().add(lblEstado);

		btnPrimeiro = new JButton("<");
		btnPrimeiro.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnPrimeiro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario
				 *btnPrimeiro
				 */
				Contato contact = new Contato();
				int id = contact.retornaPrimeiroId();
				_contato model = contact.ConsultaContatoById(id);

				txtTelefone.setText(model.get_telefone());
				txtCidade.setText(model.get_cidade());
				txtComplemento.setText(model.get_complemento());
				txtEndereco.setText(model.get_endereco());
				txtEstado.setText(model.get_estado());
				txtId.setText(String.valueOf(model.get_id()));
				txtNome.setText(model.get_nome());
				
				/*Habilita a caixa de texto Id*/
				try {
					txtId.setEnabled(true);
				}
				catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});
		btnPrimeiro.setBounds(22, 189, 53, 31);
		getContentPane().add(btnPrimeiro);

		brnAnterior = new JButton("<<");
		brnAnterior.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario
				 *btnAnterior
				 */
				int id = Integer.parseInt(txtId.getText());
				id--;
				Contato contact = new Contato();
				_contato model = contact.ConsultaContatoById(id);

				txtTelefone.setText(model.get_telefone());
				txtCidade.setText(model.get_cidade());
				txtComplemento.setText(model.get_complemento());
				txtEndereco.setText(model.get_endereco());
				txtEstado.setText(model.get_estado());
				txtId.setText(String.valueOf(model.get_id()));
				txtNome.setText(model.get_nome());//¹
			}
		});
		brnAnterior.setFont(new Font("Tahoma", Font.PLAIN, 15));
		brnAnterior.setBounds(84, 189, 60, 31);
		getContentPane().add(brnAnterior);

		btnProximo = new JButton(">>");
		btnProximo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario
				 * btnProximo
				 */
				int id = Integer.parseInt(txtId.getText());
				id++;
				Contato contact = new Contato();
				_contato model = contact.ConsultaContatoById(id);

				txtTelefone.setText(model.get_telefone());
				txtCidade.setText(model.get_cidade());
				txtComplemento.setText(model.get_complemento());
				txtEndereco.setText(model.get_endereco());
				txtEstado.setText(model.get_estado());
				txtId.setText(String.valueOf(model.get_id()));
				txtNome.setText(model.get_nome());//¹

			}
		});
		btnProximo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnProximo.setBounds(152, 189, 60, 31);
		getContentPane().add(btnProximo);

		btnUltimo = new JButton(">");
		btnUltimo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario[
				 * btnUltimo
				 */
				Contato contact = new Contato();
				int id = contact.retornaUltimoId();
				_contato model = contact.ConsultaContatoById(id);

				/*define o texto do campo txtTelefone 
				 * retornando o metodo do objeto model*/
				txtTelefone.setText(model.get_telefone());
				txtCidade.setText(model.get_cidade());
				txtComplemento.setText(model.get_complemento());
				txtEndereco.setText(model.get_endereco());
				txtEstado.setText(model.get_estado());
				txtId.setText(String.valueOf(model.get_id()));
				txtNome.setText(model.get_nome());//¹
				
				/*Habilita a caixa de texto Id*/
				try {
					txtId.setEnabled(true);
				}
				catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});
		btnUltimo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnUltimo.setBounds(219, 189, 53, 31);
		getContentPane().add(btnUltimo);

		btnNovo = new JButton("Novo");
		btnNovo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario
				 * btnNovo
				 */
				
				/*Limpa todos os campos da Agenda*/
				txtTelefone.setText("");
				txtCidade.setText("");
				txtComplemento.setText("");
				txtEndereco.setText("");
				txtEstado.setText("");
				txtId.setText("");
				txtNome.setText("");

				/*Deixa a caixa de texto do Id inalterável*/
				txtId.setEnabled(false);
				
				/*Armazena a informação de que o botão foi clicado*/
				clicouEmNovo = true;
			}
		});
		btnNovo.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnNovo.setBounds(382, 190, 78, 31);
		getContentPane().add(btnNovo);

		btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario
				 * btnSalvar
				 */
				Contato contact = new Contato();
				_contato model = new _contato();
				
				/*Se no ConsultaContatoTelefone houve um retorno que seja 1
				 * ele ira dar as opções: Salvar, Atualizar e Cancelar
				 */
				if(contact.ConsultaContatoTelefone(txtTelefone.getText()) == 1) {
					model.set_cidade(txtCidade.getText());
					model.set_complemento(txtComplemento.getText());
					model.set_endereco(txtEndereco.getText());
					model.set_estado(txtEstado.getText());
					model.set_nome(txtNome.getText());
					model.set_telefone(txtTelefone.getText());//¹
					Object[] options = {"Salvar", "Atualizar", "Cancelar"};
					int opcao = JOptionPane.showOptionDialog(null,"Esse contato já está registrado, deseja continuar?","Confirmação",
							JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE,null, options,options[0] );
					
					/*A opção 0 significa que o usuário decidiu Salvar*/
					if (opcao == 0) {
						
						contact.InsereContato(model);
						JOptionPane.showMessageDialog(null, "Contato salvo com sucesso");
					}
					
					/*A opção 1 significa que o usuário decidiu Atualizar*/
					else if (opcao== 1) {						
						if(txtId.isEnabled()) {
							model.set_id(Integer.parseInt(txtId.getText()));
							contact.AtualizaContato(model);	
						}
						else if(!txtId.isEnabled()) {
							model.set_telefone(txtTelefone.getText());
							contact.AtualizaContatoByTelefone(model);
						}
						JOptionPane.showMessageDialog(null, "Contato atualizado com sucesso");
					}
					
					/*A opção 2 significa que o usuário decidiu Cancelar*/
					else if (opcao == 2) {
						txtCidade.setText("");
						txtComplemento.setText("");
						txtEndereco.setText("");
						txtEstado.setText("");
						txtNome.setText("");
						txtTelefone.setText("");
						txtId.setEnabled(false);
					}
					
					/*Caso a janela seja fechada*/
					else {
						JOptionPane.showMessageDialog(null, "Você fechou a janela.");
					}
				
				/*Caso o telefone não seja o mesmo, 
				 * o código seguirá o padrão de
				 * salvar ou atualizar o contato*/
				}else {
					model.set_cidade(txtCidade.getText());
					model.set_complemento(txtComplemento.getText());
					model.set_endereco(txtEndereco.getText());
					model.set_estado(txtEstado.getText());
					model.set_nome(txtNome.getText());
					model.set_telefone(txtTelefone.getText());//¹
					if(txtId.isEnabled()== false) {
						contact.InsereContato(model);
						JOptionPane.showMessageDialog(null, "Contato salvo com sucesso");
					}else {
						model.set_id(Integer.parseInt(txtId.getText()));
						contact.AtualizaContato(model);
						JOptionPane.showMessageDialog(null, "Contato atualizado com sucesso");
					}
				}
			}
		});
		btnSalvar.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnSalvar.setBounds(470, 190, 78, 31);
		getContentPane().add(btnSalvar);

		btnDelete = new JButton("Excluir");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/*programação dos botões de navegação do formulario
				 * btnDelete
				 */				
				Contato contact = new Contato ();
				_contato model = new _contato();

				if (txtId.getText().isEmpty()){
					JOptionPane.showMessageDialog(null, "Selecione um contato para deletar");
				}else{
				model.set_id(Integer.parseInt(txtId.getText()));
				contact.DeletaContato(model);
				JOptionPane.showMessageDialog(null, "Contato Excluído com Sucesso");
				contact.AjustaId(model.get_id());
				}				
			}
		});
		btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnDelete.setBounds(292, 189, 78, 31);
		getContentPane().add(btnDelete);

		/*chama a classe _contato do pacote Model*/
		_contato c = new _contato();
		
		/*Chama a classe Contato do pacote Control*/
		Contato cont = new Contato();

		int id = cont.retornaUltimoId();
		if(id != 0) {
			c = cont.ConsultaContatoById(id);

			/*
			 * Aqui são todos Chamados dos atributos da
			 * Classe '_contato' do pacote 'Model'
			 * que definem como texto para adicionar a 'c'
			 */
			txtTelefone.setText(c.get_telefone());
			txtCidade.setText(c.get_cidade());
			txtComplemento.setText(c.get_complemento());
			txtEndereco.setText(c.get_endereco());
			txtEstado.setText(c.get_estado());
			txtId.setText(String.valueOf(c.get_id()));
			txtNome.setText(c.get_nome());
			txtId.setEnabled(true);

		}else {
			txtId.setEnabled(false);
		}

	}
}
