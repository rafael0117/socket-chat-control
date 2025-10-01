package com.socket.servidor;
import java.awt.EventQueue;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Set;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import com.socket.controlador.ControladorEquipo;
import com.socket.entidad.Equipo;
import com.socket.entidad.Mensaje;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.Component;
import java.awt.Rectangle;
import javax.swing.JTable;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.ComponentOrientation;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class frmServidor extends JFrame  implements MouseListener, ActionListener,Runnable{

	public static ControladorEquipo apEquipo=new ControladorEquipo();
	private String archivo ="";
	private int PUERTO=1025;
	//arreglo
	public static frmChat arreglo[]=new frmChat[40];
	
	private JPanel contentPane;
	private JTable tblMensajes;
	private JTextField txtDireccionDestino;
	private JButton btnApagar;
	private JButton btnReiniciar;
	private JButton btnBloquear;
	private JButton btnDesbloquear;
	private JButton btnEscoger;
	private JLabel lblRuta;
	private JButton btnEnviar;
	private JButton btnTraerArchivos;
	private JTable tblEquipos;
	private JScrollPane scrollPane_1;
	private JScrollPane scrollPane;
	private JButton btnCerrar;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmServidor frame = new frmServidor();
					frame.setVisible(true);
				}
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public frmServidor() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Control PC");
		setBounds(100, 100, 1060, 578);
		contentPane = new JPanel();
		contentPane.setInheritsPopupMenu(true);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(207, 11, 832, 368);
		contentPane.add(scrollPane);
		
		tblMensajes = new JTable();
		scrollPane.setViewportView(tblMensajes);
		tblMensajes.addMouseListener(this);
		tblMensajes.setFillsViewportHeight(true);
		//Enviar el modelo "mEstudiantes" al JTable "tblEstudiantes"
		tblMensajes.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"IP", "Equipo", "Hora", "Pregunta"
			}
		));
		tblMensajes.getColumnModel().getColumn(1).setPreferredWidth(100);
		tblMensajes.getColumnModel().getColumn(2).setPreferredWidth(84);
		tblMensajes.getColumnModel().getColumn(3).setPreferredWidth(292);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "Acci\u00F3n", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_1.setBounds(10, 399, 463, 129);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		btnApagar = new JButton("");
		btnApagar.setToolTipText("Apagar");
		btnApagar.addActionListener(this);
		btnApagar.setIcon(new ImageIcon(frmServidor.class.getResource("/img/apagar.png")));
		btnApagar.setBounds(10, 24, 55, 64);
		panel_1.add(btnApagar);
		
		btnReiniciar = new JButton("");
		btnReiniciar.setToolTipText("Reiniciar");
		btnReiniciar.addActionListener(this);
		btnReiniciar.setIcon(new ImageIcon(frmServidor.class.getResource("/img/reiniciar.png")));
		btnReiniciar.setBounds(75, 24, 55, 64);
		panel_1.add(btnReiniciar);
		
		btnBloquear = new JButton("");
		btnBloquear.setToolTipText("Bloquear");
		btnBloquear.addActionListener(this);
		btnBloquear.setIcon(new ImageIcon(frmServidor.class.getResource("/img/pantalla.png")));
		btnBloquear.setBounds(140, 24, 65, 64);
		panel_1.add(btnBloquear);
		
		btnDesbloquear = new JButton("");
		btnDesbloquear.setToolTipText("Desbloquear");
		btnDesbloquear.setIcon(new ImageIcon(frmServidor.class.getResource("/img/desbloquear.png")));
		btnDesbloquear.setBounds(215, 24, 65, 64);
		panel_1.add(btnDesbloquear);
		
		btnTraerArchivos = new JButton("");
		btnTraerArchivos.addActionListener(this);
		btnTraerArchivos.setIcon(new ImageIcon(frmServidor.class.getResource("/img/traerArchivo.png")));
		btnTraerArchivos.setToolTipText("Traer Archivos");
		btnTraerArchivos.setBounds(290, 24, 65, 64);
		panel_1.add(btnTraerArchivos);
		
		btnCerrar = new JButton("");
		btnCerrar.addActionListener(this);
		btnCerrar.setIcon(new ImageIcon(frmServidor.class.getResource("/img/cerrarServidor.png")));
		btnCerrar.setBounds(365, 24, 65, 64);
		panel_1.add(btnCerrar);
		btnDesbloquear.addActionListener(this);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Enviar Archivos", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel_2.setBounds(488, 399, 534, 119);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblDestino = new JLabel("Destino:");
		lblDestino.setBounds(10, 74, 71, 14);
		panel_2.add(lblDestino);
		
		txtDireccionDestino = new JTextField();
		txtDireccionDestino.setText("D:/");
		txtDireccionDestino.setBounds(60, 71, 250, 20);
		panel_2.add(txtDireccionDestino);
		txtDireccionDestino.setColumns(10);
		
		btnEscoger = new JButton("");
		btnEscoger.setToolTipText("Seleccione Archivo");
		btnEscoger.setIcon(new ImageIcon(frmServidor.class.getResource("/img/buscarArchivos.png")));
		btnEscoger.addActionListener(this);
		btnEscoger.setBounds(332, 30, 71, 64);
		panel_2.add(btnEscoger);
		
		lblRuta = new JLabel("c:/");
		lblRuta.setBounds(10, 37, 300, 14);
		panel_2.add(lblRuta);
		
		btnEnviar = new JButton("");
		btnEnviar.setBounds(413, 30, 55, 64);
		panel_2.add(btnEnviar);
		btnEnviar.setToolTipText("Enviar Archivo");
		btnEnviar.setIcon(new ImageIcon(frmServidor.class.getResource("/img/enviarArchivos.png")));
		btnEnviar.addActionListener(this);

		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 11, 187, 368);
		contentPane.add(scrollPane_1);
		
		tblEquipos = new JTable();
		tblEquipos.addMouseListener(this);
		tblEquipos.setFillsViewportHeight(true);
		scrollPane_1.setViewportView(tblEquipos);
		
		tblEquipos.setModel(new DefaultTableModel(
			new Object[][] {
				{null},
			},
			new String[] {
				"IP"
			}
		));
		tblEquipos.getColumnModel().getColumn(0).setPreferredWidth(213);
		
		
		//Crear Hilo
		Thread hilo=new Thread(this);
		//iniciar hilo
		hilo.start();
		//inicializar arreglo
		Arrays.setAll(arreglo, e->new frmChat());
	}
	
	public void mouseClicked(final MouseEvent arg0) {
		if (arg0.getSource() == tblEquipos) {
			mouseClickedTblEquipos(arg0);
		}
	}
	public void mouseEntered(final MouseEvent arg0) {
	}
	public void mouseExited(final MouseEvent arg0) {
	}
	public void mousePressed(final MouseEvent arg0) {
	}
	public void mouseReleased(final MouseEvent arg0) {
		
	
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
		if (e.getSource() == btnTraerArchivos) {
			actionPerformedBtnTraerArchivos(e);
		}
		if (e.getSource() == btnEnviar) {
			actionPerformedBtnEnviar(e);
		}
		if (e.getSource() == btnEscoger) {
			actionPerformedBtnEscoger(e);
		}
		if (e.getSource() == btnDesbloquear) {
			actionPerformedBtnDesbloquear(e);
		}
		if (e.getSource() == btnBloquear) {
			actionPerformedBtnBloquear(e);
		}
		if (e.getSource() == btnReiniciar) {
			actionPerformedBtnReiniciar(e);
		}
		if (e.getSource() == btnApagar) {
			actionPerformedBtnApagar(e);
		}
	}

	protected void actionPerformedBtnApagar(ActionEvent e) {
		acciones("APAGAR");
	}
	protected void actionPerformedBtnReiniciar(ActionEvent e) {
		acciones("REINICIAR");
	}
	protected void actionPerformedBtnBloquear(ActionEvent e) {
		acciones("BLOQUEAR");
	}
	protected void actionPerformedBtnDesbloquear(ActionEvent e) {
		acciones("DESBLOQUEAR");
	}
	protected void actionPerformedBtnTraerArchivos(ActionEvent e) {
		acciones("TRAER");
	}
	protected void actionPerformedBtnEscoger(ActionEvent e) {
		//crear objeto de la clase JFileChooser
		JFileChooser ventana=new JFileChooser();
		//mostrar ventana
		int boton = ventana.showOpenDialog(this);
		if(boton==0)
			lblRuta.setText(ventana.getSelectedFile().getPath());
	}
	protected void actionPerformedBtnEnviar(ActionEvent e) {
		try {
			String IP=tblEquipos.getValueAt(tblEquipos.getSelectedRow(),0).toString();
			Socket envia=new Socket(IP,1025);
			Mensaje obj=new Mensaje();
			obj.setAccion("ENVIAR_ARCHIVO");
			File archivo = new File(lblRuta.getText());
			obj.setNombreArchivo(archivo.getName());
			obj.setDireccionDestino(txtDireccionDestino.getText());
			obj.setArchivo(Files.readAllBytes(archivo.toPath()));
			ObjectOutputStream salida=new ObjectOutputStream(envia.getOutputStream());
			salida.writeObject(obj);//serializar
			salida.close();
			envia.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	
	protected void mouseClickedTblEquipos(final MouseEvent e) {
	    int filaSeleccionada = tblEquipos.getSelectedRow();
	    if (filaSeleccionada == -1) {
	        // No hay fila seleccionada, no hacemos nada o mostramos mensaje
	        return;
	    }

	    String ip = tblEquipos.getValueAt(filaSeleccionada, 0).toString();
	    Equipo bean = apEquipo.buscar(ip);
	    if (bean != null && bean.getActivo() == false) {
	        bean.setActivo(true);
	        arreglo[bean.getPosicion()].setVisible(true);
	        arreglo[bean.getPosicion()].lblIP.setText(ip);
	        arreglo[bean.getPosicion()].lblEquipo.setText(bean.getNombre());
	    }
	}
	
	//Mostrar mensaje en el JTable
	void mensajeChat(Mensaje men) {
		//buscar equipo
		Equipo bean=apEquipo.buscar(men.getIpOrigen());
		//validar atributo activo del objeto bean
		if(bean.getActivo()==false) {
			//obtener modelo de la tabla tblMensajes
			DefaultTableModel modelo=(DefaultTableModel) tblMensajes.getModel();
			//adicionar dentro del objeto modelo datos del objeto m
			modelo.addRow(new Object[] {men.getIpOrigen(),men.getNombre(),
											men.getHora(),men.getPregunta()});
		}
		else
			arreglo[bean.getPosicion()].txtS.append("Cliente : "+men.getPregunta()+"\n");
	}
	void listado(){
		DefaultTableModel modelo=(DefaultTableModel) tblEquipos.getModel();
		modelo.setRowCount(0);
		//bucle
		apEquipo.getData().forEach(e->modelo.addRow(new Object[] {e.getIp()}));
		
	}
	void acciones(String accion){
	    try {
	        int filaSeleccionada = tblEquipos.getSelectedRow();
	        if (filaSeleccionada == -1) {
	            // Mostrar mensaje y evitar continuar si no hay selección
	            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona un equipo de la lista.");
	            return;
	        }
	        
	        String IP = tblEquipos.getValueAt(filaSeleccionada, 0).toString();
	        Socket envia = new Socket(IP, 1025);
	        
	        Mensaje obj = new Mensaje();
	        obj.setAccion(accion);  // Usa la acción que recibes como parámetro
	        
	        ObjectOutputStream salida = new ObjectOutputStream(envia.getOutputStream());
	        salida.writeObject(obj); // Serializar y enviar mensaje
	        
	        salida.close();
	        envia.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		System.exit(0);
	}

	@Override
	public void run() {
		try {
			//crear objeto de a clase SererSocket para liberar un puerto
			ServerSocket server=new ServerSocket(1024);
			//declarar
			Socket cliente;
			while(true) {
				//capturar peticicón del cliente
				cliente=server.accept();
				//recuperar el mensaje que viene del cliente
				ObjectInputStream entrada=new ObjectInputStream(cliente.getInputStream());
				//recuperar el objeto "obj"
				Mensaje m= (Mensaje) entrada.readObject();//deserializar
				//validar acción
				if(m.getAccion().equals("PREGUNTA")) {
					if(apEquipo.buscar(m.getIpOrigen())==null) {
						apEquipo.adicionar(m);
						listado();
					}
					mensajeChat(m);
				}
				else if(m.getAccion().equals("RECIBIR")) {
					String destino=txtDireccionDestino.getText();
					destino=destino+"_"+m.getIpOrigen()+"_"+m.getNombre()+"/";
					File carpeta=new File(destino);
					carpeta.mkdirs();
					Files.write(Paths.get(destino+m.getNombreArchivo()), m.getArchivo());
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
}







