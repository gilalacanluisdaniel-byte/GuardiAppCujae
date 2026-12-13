package interfaz;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;

import logica.Estudiante;
import logica.Persona;
import logica.Sistema;
import logica.Trabajador;
import logica.Turno;

public class Principal extends JFrame {
	private static final long serialVersionUID = 1L;
	private Sistema sistema;
	private JTable tabla;
	private JLabel lblTitulo;

	public Principal(Sistema sistema) {
		this.sistema = sistema;
		setTitle("GuardiApp Cujae");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(900, 550);
		setLocationRelativeTo(null);

		// 1. Creamos un panel para la parte de arriba
		JPanel panelNorte = new JPanel(new BorderLayout());

		// 2. Agregamos la barra de herramientas a ese panel
		panelNorte.add(crearBarraHerramientas(), BorderLayout.NORTH);

		// 3. Tu título actual
		lblTitulo = new JLabel("Seleccione una opción en los botones de arriba");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 14));
		panelNorte.add(lblTitulo, BorderLayout.SOUTH); // Lo ponemos debajo de la barra

		JPanel contenido = new JPanel(new BorderLayout(0, 8));
		contenido.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contenido);

		// 4. Agregamos todo el panel norte (barra + titulo) al contenido principal
		contenido.add(panelNorte, BorderLayout.NORTH);

		tabla = new JTable(new Tabla(new ArrayList<Persona>()));
		tabla.setRowHeight(22);
		tabla.getTableHeader().setReorderingAllowed(false);
		contenido.add(new JScrollPane(tabla), BorderLayout.CENTER);
	}


	//  Barra con botones visuales
	private JToolBar crearBarraHerramientas()
	{
		JToolBar toolBar = new JToolBar();
		toolBar.setFloatable(false);
		
		JButton btnEditar = new JButton("Editar");
		btnEditar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        editarPersonaSeleccionada();
		    }
		});

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        eliminarPersonaSeleccionada();
		    }
		});


		JButton btnRegistrar = new JButton("Registrar Persona");
		btnRegistrar.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e)
			{
				abrirFormularioRegistro(); // Llamamos al método que crearemos abajo
			}
		});

		JButton btnPersonas = new JButton(" Ver Personas");
		btnPersonas.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				mostrarTodasLasPersonas();
			}
		});

		JButton btnTurnos = new JButton(" Turnos");
		btnTurnos.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e) 
			{
				mostrarTurnos(); // Aquí llamamos a la lógica que acabamos de poner
			}
		});

		JButton btnReportes = new JButton(" Reportes");
		btnReportes.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e)
			{
				String[] opciones = {"Mujeres guardia sábado", "Estudiantes 2 festivos", "Trabajadores fin de mes", "Más guardias un día"};
				int seleccion = JOptionPane.showOptionDialog(Principal.this, "Seleccione el reporte:", "Reportes",
						JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

				if (seleccion == 0) 
				{
					reporte1();
				} else if (seleccion == 1) 
				{
					reporte2();
				} else if (seleccion == 2)
				{
					reporte3();
				} else if (seleccion == 3)
				{
					reporte4();
				}
			}
		});

		toolBar.add(btnPersonas);
		toolBar.addSeparator();
		toolBar.add(btnTurnos);
		toolBar.add(btnEditar);
		toolBar.add(btnEliminar);
		toolBar.add(btnRegistrar);
		toolBar.addSeparator();
		toolBar.add(btnReportes);

		return toolBar;  
	}

	// logica tabla
	private void mostrar(String titulo, List<? extends Persona> lista) {
		lblTitulo.setText(titulo);
		tabla.setModel(new Tabla(lista));
	}

	private void mostrarTodasLasPersonas() {
		mostrar("Todas las Personas Registradas", sistema.getPersonas());
	}


	// logica boton turno
	private void mostrarTurnos() 
	{
		String ciBuscar = JOptionPane.showInputDialog(this, "Ingrese el CI de la persona para ver sus turnos:");
		if (ciBuscar != null && !ciBuscar.trim().isEmpty()) 
		{

			Persona personaEncontrada = null;

			for (Persona p : sistema.getPersonas())
			{
				if (p.getCi().equals(ciBuscar.trim()))
				{
					personaEncontrada = p;
					break;
				}
			}
			if (personaEncontrada != null)
			{
				ArrayList<Turno> listaTurnos = personaEncontrada.getTurnos(); 

				if (listaTurnos == null || listaTurnos.isEmpty()) 
				{
					JOptionPane.showMessageDialog(this, "La persona " + personaEncontrada.getNombreApellidos() + " no tiene turnos asignados.", "Sin turnos", JOptionPane.INFORMATION_MESSAGE);
				} else 
				{
					// 4. Mostramos los turnos en un cuadro de texto
					StringBuilder mensaje = new StringBuilder();
					mensaje.append("Turnos de: ").append(personaEncontrada.getNombreApellidos()).append("\n\n");

					for (Turno t : listaTurnos) 
					{
						mensaje.append("- ").append(t.toString()).append("\n"); 
					}

					// Mostramos el resultado en una ventana emergente con scroll
					JTextArea textArea = new JTextArea(mensaje.toString());
					textArea.setEditable(false);
					textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
					JScrollPane scrollPane = new JScrollPane(textArea);
					scrollPane.setPreferredSize(new Dimension(400, 200));

					JOptionPane.showMessageDialog(this, scrollPane, "Consulta de Turnos", JOptionPane.INFORMATION_MESSAGE);
				}
			} else 
			{
				// Si no se encuentra la persona
				JOptionPane.showMessageDialog(this, "No se encontró ninguna persona con el CI: " + ciBuscar, "Error", JOptionPane.ERROR_MESSAGE);
			}
		}

	}
	private void editarPersonaSeleccionada() {
	    int filaSeleccionada = tabla.getSelectedRow();

	    if (filaSeleccionada == -1) {
	        JOptionPane.showMessageDialog(this, "Por favor, seleccione una persona de la tabla primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
	    } else {
	        String ciBuscar = (String) tabla.getValueAt(filaSeleccionada, 3);
	        Persona personaEditar = null;
	        
	        for (Persona p : sistema.getPersonas()) {
	            if (p.getCi().equals(ciBuscar)) {
	                personaEditar = p;
	                break;
	            }
	        }

	        if ( personaEditar != null) {
	        	final Persona personaFinal=personaEditar;
	            final JDialog dialogo = new JDialog(this, "Editar Persona", true);
	            dialogo.setSize(400, 320); // Un poco más alto para acomodar el nuevo panel
	            dialogo.setLocationRelativeTo(this);
	            dialogo.setLayout(new BorderLayout());

	            // Panel de los campos de texto
	            JPanel panelCentro = new JPanel(new GridLayout(4, 2, 10, 10));
	            panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

	            String[] partesNombre = personaEditar.getNombreApellidos().split(" ");
	            String n1 = partesNombre[0];
	            String a1 = partesNombre.length > 1 ? partesNombre[1] : "";
	            String a2 = partesNombre.length > 2 ? partesNombre[2] : "";

	            final JTextField txtNombre = new JTextField(n1);
	            final JTextField txtApellido1 = new JTextField(a1);
	            final JTextField txtApellido2 = new JTextField(a2);
	            JTextField txtCi = new JTextField(personaEditar.getCi());
	            txtCi.setEditable(false); // El CI no se puede cambiar

	            panelCentro.add(new JLabel("Nombre:"));
	            panelCentro.add(txtNombre);
	            panelCentro.add(new JLabel("1er Apellido:"));
	            panelCentro.add(txtApellido1);
	            panelCentro.add(new JLabel("2do Apellido:"));
	            panelCentro.add(txtApellido2);
	            panelCentro.add(new JLabel("CI (No editable):"));
	            panelCentro.add(txtCi);

	            // Panel para el Tipo (Trabajador o Estudiante)
	            JPanel panelTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
	            panelTipo.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));
	            panelTipo.add(new JLabel("Tipo: "));
	            final JRadioButton rbTrabajador = new JRadioButton("Trabajador");
	            JRadioButton rbEstudiante = new JRadioButton("Estudiante");
	            
	            // Seleccionamos por defecto el tipo que ya tiene la persona
	            if (personaEditar instanceof Trabajador) {
	                rbTrabajador.setSelected(true);
	            } else {
	                rbEstudiante.setSelected(true);
	            }
	            
	            ButtonGroup grupoTipo = new ButtonGroup();
	            grupoTipo.add(rbTrabajador);
	            grupoTipo.add(rbEstudiante);
	            panelTipo.add(rbTrabajador);
	            panelTipo.add(rbEstudiante);

	            // Panel de botones
	            JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
	            JButton btnAceptar = new JButton("Guardar Cambios");
	            JButton btnCancelar = new JButton("Cancelar");
	            panelBotones.add(btnAceptar);
	            panelBotones.add(btnCancelar);

	            dialogo.add(panelCentro, BorderLayout.CENTER);
	            dialogo.add(panelTipo, BorderLayout.NORTH);
	            dialogo.add(panelBotones, BorderLayout.SOUTH);

	            btnCancelar.addActionListener(new ActionListener() {
	                public void actionPerformed(ActionEvent e) {
	                    dialogo.dispose();
	                }
	            });

	            btnAceptar.addActionListener(new ActionListener() {
	                public void actionPerformed(ActionEvent e) {
	                    String nuevoNombre = txtNombre.getText().trim();
	                    String nuevoAp1 = txtApellido1.getText().trim();
	                    String nuevoAp2 = txtApellido2.getText().trim();

	                    if (nuevoNombre.isEmpty() || nuevoAp1.isEmpty()) {
	                        JOptionPane.showMessageDialog(dialogo, "El nombre y el primer apellido son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
	                    } else {
	                        try {
	                            String nombreCompleto = nuevoNombre + " " + nuevoAp1 + " " + nuevoAp2;
	                            
	                            // Mantenemos el sexo original de la persona ya que no se edita en esta ventana
	                            char sexoOriginal = personaFinal.getSexo();

	                            if (rbTrabajador.isSelected()) {
	                                // Si se seleccionó Trabajador
	                                if (personaFinal instanceof Trabajador) {
	                                    // Ya era trabajador, solo actualizamos el nombre
	                                    personaFinal.setNombreApellidos(nombreCompleto);
	                                } else {
	                                    // Era estudiante, lo borramos y creamos el Trabajador
	                                    Trabajador nuevo = new Trabajador(personaFinal.getCi(), nombreCompleto, sexoOriginal, 'S', null, null, "Ninguno");
	                                    sistema.getPersonas().remove(personaFinal);
	                                    sistema.agregarPersona(nuevo);
	                                }
	                            } else {
	                                // Si se seleccionó Estudiante
	                                if (personaFinal instanceof Estudiante) {
	                                    // Ya era estudiante, solo actualizamos el nombre
	                                    personaFinal.setNombreApellidos(nombreCompleto);
	                                } else {
	                                    // Era trabajador, lo borramos y creamos el Estudiante
	                                    Estudiante nuevo = new Estudiante(personaFinal.getCi(), nombreCompleto, sexoOriginal, 'S');
	                                    sistema.getPersonas().remove(personaFinal);
	                                    sistema.agregarPersona(nuevo);
	                                }
	                            }

	                            mostrarTodasLasPersonas(); // Refrescamos la tabla
	                            dialogo.dispose();
	                            JOptionPane.showMessageDialog(Principal.this, "Datos actualizados correctamente.");

	                        } catch (IllegalArgumentException ex) {
	                            JOptionPane.showMessageDialog(dialogo, "Error: " + ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
	                        }
	                    }
	                }
	            });

	            dialogo.setVisible(true);
	        }
	    }
	}

	private void eliminarPersonaSeleccionada() {
	    int filaSeleccionada = tabla.getSelectedRow();

	    if (filaSeleccionada == -1) {
	        JOptionPane.showMessageDialog(this, "Por favor, seleccione una persona de la tabla primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
	    } else {
	        // Obtenemos el CI de la columna 3 (según tu tabla)
	        String ci = (String) tabla.getValueAt(filaSeleccionada, 3);
	        
	        // Buscamos a la persona en el sistema
	        Persona personaAEliminar = null;
	        for (Persona p : sistema.getPersonas()) {
	            if (p.getCi().equals(ci)) {
	                personaAEliminar = p;
	            }
	        }

	        if (personaAEliminar != null) {
	            int confirmacion = JOptionPane.showConfirmDialog(this, 
	                "¿Está seguro que desea eliminar a " + personaAEliminar.getNombreApellidos() + "?", 
	                "Confirmar Eliminación", 
	                JOptionPane.YES_NO_OPTION);

	            if (confirmacion == JOptionPane.YES_OPTION) {
	                sistema.getPersonas().remove(personaAEliminar);
	                mostrarTodasLasPersonas(); // Refrescamos la tabla
	                JOptionPane.showMessageDialog(this, "Persona eliminada correctamente.");
	            }
	        }
	    }
	}

	private void abrirFormularioRegistro() {
		final JDialog dialogo = new JDialog(this, "Registrar Nueva Persona", true);
		dialogo.setSize(400, 350);
		dialogo.setLocationRelativeTo(this);
		dialogo.setLayout(new BorderLayout());

		// 2. Panel central para los campos de texto
		JPanel panelCentro = new JPanel(new GridLayout(4, 2, 10, 10));
		panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		final JTextField txtNombre = new JTextField();
		final JTextField txtApellido1 = new JTextField();
		final JTextField txtApellido2 = new JTextField();
		final JTextField txtCi = new JTextField();

		panelCentro.add(new JLabel("Nombre:"));
		panelCentro.add(txtNombre);
		panelCentro.add(new JLabel("1er Apellido:"));
		panelCentro.add(txtApellido1);
		panelCentro.add(new JLabel("2do Apellido:"));
		panelCentro.add(txtApellido2);
		panelCentro.add(new JLabel("CI (11 dígitos):"));
		panelCentro.add(txtCi);

		// 3. Panel para los RadioButtons
		JPanel panelRadios = new JPanel(new GridLayout(2, 1));
		panelRadios.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));

		// Grupo Tipo
		JPanel panelTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelTipo.add(new JLabel("Tipo: "));
		final JRadioButton rbTrabajador = new JRadioButton("Trabajador", true);
		JRadioButton rbEstudiante = new JRadioButton("Estudiante");
		ButtonGroup grupoTipo = new ButtonGroup();
		grupoTipo.add(rbTrabajador);
		grupoTipo.add(rbEstudiante);
		panelTipo.add(rbTrabajador);
		panelTipo.add(rbEstudiante);

		// Grupo Sexo
		JPanel panelSexo = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelSexo.add(new JLabel("Sexo: "));
		final JRadioButton rbVaron = new JRadioButton("Varón", true);
		JRadioButton rbHembra = new JRadioButton("Hembra");
		ButtonGroup grupoSexo = new ButtonGroup();
		grupoSexo.add(rbVaron);
		grupoSexo.add(rbHembra);
		panelSexo.add(rbVaron);
		panelSexo.add(rbHembra);

		panelRadios.add(panelTipo);
		panelRadios.add(panelSexo);

		// 4. Panel inferior para los botones Aceptar/Cancelar
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton btnAceptar = new JButton("Aceptar");
		JButton btnCancelar = new JButton("Cancelar");
		panelBotones.add(btnAceptar);
		panelBotones.add(btnCancelar);

		// 5. Ensamblamos la ventana
		dialogo.add(panelCentro, BorderLayout.CENTER);
		dialogo.add(panelRadios, BorderLayout.NORTH);
		dialogo.add(panelBotones, BorderLayout.SOUTH);

		// 6. Lógica del botón Cancelar
		btnCancelar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dialogo.dispose();
			}
		});
			// 7. Lógica del botón Aceptar
			btnAceptar.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e) {
		            String nombre = txtNombre.getText().trim();
		            String apellido1 = txtApellido1.getText().trim();
		            String ci = txtCi.getText().trim();

		            // Validamos paso a paso con if-else
		            if (nombre.isEmpty() || apellido1.isEmpty() || ci.isEmpty()) {
		                JOptionPane.showMessageDialog(dialogo, "Los campos Nombre, 1er Apellido y CI son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
		            } else if (ci.length() != 11) {
		                JOptionPane.showMessageDialog(dialogo, "El CI debe tener exactamente 11 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
		            } else {

		            	try {
		                    String apellido2 = txtApellido2.getText().trim();
		                    String nombreCompleto = nombre + " " + apellido1 + " " + apellido2;
		                    
		                    char sexo = rbVaron.isSelected() ? 'M' : 'F';

		                    if (rbTrabajador.isSelected()) {
		                        Trabajador nuevo = new Trabajador(ci, nombreCompleto, sexo, 'S', null, null, "Ninguno");
		                        sistema.agregarPersona(nuevo);
		                    } else {
		                        Estudiante nuevo = new Estudiante(ci, nombreCompleto, sexo, 'S');
		                        sistema.agregarPersona(nuevo);
		                    }

		                    // Actualizamos la tabla, cerramos el diálogo y avisamos
		                    mostrarTodasLasPersonas(); 
		                    dialogo.dispose();
		                    JOptionPane.showMessageDialog(Principal.this, "Persona registrada con éxito.");

		                } catch (IllegalArgumentException ex) {
		                    // Atrapamos los errores lanzados por tu clase Persona
		                    JOptionPane.showMessageDialog(dialogo, "Error al registrar: " + ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
		                }
		            }
		        }
		    });

		    dialogo.setVisible(true);
		}


		// reportes
		private Integer pedirIdGuardia() {
			Integer idGuardia = null; 
		    
		    String texto = JOptionPane.showInputDialog(this, "Identificador de la guardia:", "Reporte", JOptionPane.QUESTION_MESSAGE);

		    if (texto != null) { 
		        try {
		            idGuardia = Integer.parseInt(texto.trim()); 
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(this, "El identificador debe ser un numero entero.", "Error", JOptionPane.ERROR_MESSAGE);
		        }
		    }

		    return idGuardia; 
		}

		private void reporte1() {
			Integer id = pedirIdGuardia();
			if (id != null) {
				mostrar("Reporte 1: Mujeres que hicieron guardia los sábados (guardia " + id + ")", sistema.mujeresGuardiaSabado(id));
			}
		}

		private void reporte2() {
			Integer id = pedirIdGuardia();
			if (id != null) {
				mostrar("Reporte 2: Estudiantes con guardia en dos días festivos (guardia " + id + ")", sistema.estudiantesDosFestivos(id));
			}
		}

		private void reporte3() {
			mostrar("Reporte 3: Trabajadores que se incorporan a fin de mes", sistema.entrarFinMes());
		}

		private void reporte4() {
			String[] dias = { "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo" };
			JComboBox<String> combo = new JComboBox<String>(dias);
			int op = JOptionPane.showConfirmDialog(this, combo, "Día de la semana", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
			if (op == JOptionPane.OK_OPTION) {
				String dia = (String) combo.getSelectedItem();
				mostrar("Reporte 4: Estudiantes con más guardias el " + dia, sistema.masGuardiaDia(dia));
			}
		}
	}