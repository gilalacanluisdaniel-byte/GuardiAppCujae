
package interfaz;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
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

		JPanel panelNorte = new JPanel(new BorderLayout());
		panelNorte.add(crearBarraHerramientas(), BorderLayout.NORTH);

		lblTitulo = new JLabel("Seleccione una opción en los botones de arriba");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 14));
		panelNorte.add(lblTitulo, BorderLayout.SOUTH);

		JPanel contenido = new JPanel(new BorderLayout(0, 8));
		contenido.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contenido);

		contenido.add(panelNorte, BorderLayout.NORTH);

		tabla = new JTable(new Tabla(new ArrayList<Persona>()));
		tabla.setRowHeight(22);
		tabla.getTableHeader().setReorderingAllowed(false);
		contenido.add(new JScrollPane(tabla), BorderLayout.CENTER);

		mostrarTodasLasPersonas();
	}

	private JToolBar crearBarraHerramientas() {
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
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirFormularioRegistro();
			}
		});

		JButton btnPersonas = new JButton("Ver Personas");
		btnPersonas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarTodasLasPersonas();
			}
		});

		JButton btnPlanificar = new JButton("Planificar Guardia");
		btnPlanificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirFormularioPlanificarGuardia();
			}
		});

		JButton btnTurnos = new JButton("Turnos");
		btnTurnos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarTurnos();
			}
		});

		JButton btnReportes = new JButton("Reportes");
		btnReportes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] opciones = {
						"Mujeres guardia sábado",
						"Estudiantes 2 festivos",
						"Trabajadores fin de mes",
						"Más guardias un día"
				};
				int seleccion = JOptionPane.showOptionDialog(
						Principal.this,
						"Seleccione el reporte:",
						"Reportes",
						JOptionPane.DEFAULT_OPTION,
						JOptionPane.INFORMATION_MESSAGE,
						null,
						opciones,
						opciones[0]);

				if (seleccion == 0) {
					reporte1();
				} else if (seleccion == 1) {
					reporte2();
				} else if (seleccion == 2) {
					reporte3();
				} else if (seleccion == 3) {
					reporte4();
				}
			}
		});

		toolBar.add(btnPersonas);
		toolBar.addSeparator();
		toolBar.add(btnPlanificar);
		toolBar.add(btnTurnos);
		toolBar.add(btnEditar);
		toolBar.add(btnEliminar);
		toolBar.add(btnRegistrar);
		toolBar.addSeparator();
		toolBar.add(btnReportes);

		return toolBar;
	}

	private void mostrar(String titulo, List<? extends Persona> lista) {
		lblTitulo.setText(titulo);
		tabla.setModel(new Tabla(lista));
	}

	private void mostrarTodasLasPersonas() {
		mostrar("Todas las Personas Registradas", sistema.getPersonas());
	}

	private void abrirFormularioPlanificarGuardia() {
		final JDialog dialogo = new JDialog(this, "Planificar Guardia", true);
		dialogo.setSize(430, 420);
		dialogo.setLocationRelativeTo(this);
		dialogo.setLayout(new BorderLayout());

		JPanel panelCentro = new JPanel(new GridLayout(7, 2, 8, 8));
		panelCentro.setBorder(new EmptyBorder(15, 15, 15, 15));

		final JTextField txtId = new JTextField("1");
		final JComboBox<String> cbTipo = new JComboBox<String>(new String[] { "Lectivo", "Receso" });
		final JComboBox<String> cbDiaInicio = new JComboBox<String>(new String[] {
				"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"
		});
		final JTextField txtFechaInicio = new JTextField(LocalDate.now().toString());
		final JTextField txtFechaFin = new JTextField(LocalDate.now().plusDays(30).toString());
		final JTextField txtAusentes = new JTextField(); // CI separados por coma
		final JTextField txtFestivos = new JTextField(); // Fechas yyyy-MM-dd separadas por coma

		panelCentro.add(new JLabel("ID de la guardia:"));
		panelCentro.add(txtId);
		panelCentro.add(new JLabel("Tipo:"));
		panelCentro.add(cbTipo);
		panelCentro.add(new JLabel("Día de inicio:"));
		panelCentro.add(cbDiaInicio);
		panelCentro.add(new JLabel("Fecha inicio (yyyy-MM-dd):"));
		panelCentro.add(txtFechaInicio);
		panelCentro.add(new JLabel("Fecha fin (yyyy-MM-dd):"));
		panelCentro.add(txtFechaFin);
		panelCentro.add(new JLabel("Ausentes (CI con coma):"));
		panelCentro.add(txtAusentes);
		panelCentro.add(new JLabel("Festivos (fecha con coma):"));
		panelCentro.add(txtFestivos);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton btnAceptar = new JButton("Planificar");
		JButton btnCancelar = new JButton("Cancelar");

		btnAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(txtId.getText().trim());
					String tipo = cbTipo.getSelectedItem().toString();
					String diaInicio = cbDiaInicio.getSelectedItem().toString();
					LocalDate fechaInicio = LocalDate.parse(txtFechaInicio.getText().trim());
					LocalDate fechaFin = LocalDate.parse(txtFechaFin.getText().trim());

					ArrayList<String> ausentes = new ArrayList<String>();
					String textoAusentes = txtAusentes.getText().trim();
					if (!textoAusentes.isEmpty()) {
						String[] partesAusentes = textoAusentes.split(",");
						int i = 0;
						while (i < partesAusentes.length) {
							String ci = partesAusentes[i].trim();
							if (!ci.isEmpty()) {
								ausentes.add(ci);
							}
							i++;
						}
					}

					ArrayList<LocalDate> festivos = new ArrayList<LocalDate>();
					String textoFestivos = txtFestivos.getText().trim();

					if (!textoFestivos.isEmpty()) {
						String[] partesFestivos = textoFestivos.split(",");
						int j = 0;
						while (j < partesFestivos.length) {
							String fechaStr = partesFestivos[j].trim();
							if (!fechaStr.isEmpty()) {
								festivos.add(LocalDate.parse(fechaStr));
							}
							j++;
						}
					}

					// Llamada a la lógica existente

					if(tipo.toUpperCase().equals("LECTIVO")){
						sistema.planificarGuardia(id, tipo, diaInicio, fechaInicio, fechaFin, ausentes, festivos,null);
					}
					else{
						LocalDate fecha=fechaInicio;
					while(fecha.isBefore(fechaFin)){		
					 if(fecha.getDayOfWeek()==DayOfWeek.SATURDAY||fecha.getDayOfWeek()==DayOfWeek.SUNDAY){						
							HashMap<LocalDate,ArrayList<String>>propuestas=new HashMap<LocalDate,ArrayList<String>>();
                            //Guardar lo obtenido?						
							pedirPropuestas(fecha.getDayOfWeek().toString(),fecha.getDayOfMonth());
							
							
							if(fecha.getDayOfWeek()==DayOfWeek.SATURDAY){
								fecha=fecha.plusDays(1);
							}
							else{
								fecha=fecha.plusDays(6);
							}
						}
						 else{
							 fecha=fecha.plusDays(1);
						 }
					 }
					
					}
					dialogo.dispose();
					JOptionPane.showMessageDialog(Principal.this, "Guardia planificada correctamente.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(dialogo, "Error: " + ex.getMessage(), "Error al planificar", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialogo.dispose();
			}
		});

		panelBotones.add(btnAceptar);
		panelBotones.add(btnCancelar);

		dialogo.add(panelCentro, BorderLayout.CENTER);
		dialogo.add(panelBotones, BorderLayout.SOUTH);
		dialogo.setVisible(true);
	}


	private void pedirPropuestas(String dia,int fecha){
		final ArrayList<String>propuestas=new ArrayList<String>();
		final JDialog dialogo = new JDialog(this, "Obtener Propuestas", true);
		dialogo.setSize(430, 420);
		dialogo.setLocationRelativeTo(this);
		dialogo.setLayout(new BorderLayout());

		JPanel panelCentro = new JPanel(new GridLayout(7, 2, 8, 8));
		panelCentro.setBorder(new EmptyBorder(15, 15, 15, 15));
		final JTextField carnets=new JTextField();

		panelCentro.add(new JLabel(dia));
		panelCentro.add(new JLabel(String.valueOf(fecha)));
		panelCentro.add(new JLabel("Propuestas (CI con comas) :"));
		panelCentro.add(carnets);

		JPanel panelBotones=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton btnAceptar = new JButton("Aceptar");
		JButton btnCancelar = new JButton("Cancelar");

		btnAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {      
					ArrayList<String> listado = new ArrayList<String>();
					String textoPropuestas = carnets.getText().trim();
					if (!textoPropuestas.isEmpty()) {
						String[] partesPropuestas = textoPropuestas.split(",");
						int i = 0;
						while (i < partesPropuestas.length) {
							String ci = partesPropuestas[i].trim();
							if (!ci.isEmpty()) {
								propuestas.add(ci);
							}
							i++;
						}

					}
				}
				catch(Exception ex){
					JOptionPane.showMessageDialog(dialogo, "Error: " + ex.getMessage(), "Error al planificar", JOptionPane.ERROR_MESSAGE);
					
				}
			}  
		});
		
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialogo.dispose();
			}
		});

		panelBotones.add(btnAceptar);
		panelBotones.add(btnCancelar);

		dialogo.add(panelCentro, BorderLayout.CENTER);
		dialogo.add(panelBotones, BorderLayout.SOUTH);
		dialogo.setVisible(true);
	}




	private void mostrarTurnos() {
		String ciBuscar = JOptionPane.showInputDialog(this, "Ingrese el CI de la persona para ver sus turnos:");
		if (ciBuscar != null && !ciBuscar.trim().isEmpty()) {
			Persona personaEncontrada = null;

			for (Persona p : sistema.getPersonas()) {
				if (p.getCi() != null && p.getCi().equals(ciBuscar.trim())) {
					personaEncontrada = p;
					break;
				}
			}

			if (personaEncontrada != null) {
				ArrayList<Turno> listaTurnos = personaEncontrada.getTurnos();

				// CORREGIDO: faltaba el ||
				if (listaTurnos == null || listaTurnos.isEmpty()) {
					JOptionPane.showMessageDialog(this,"La persona " + personaEncontrada.getNombreApellidos() + " no tiene turnos asignados.","Sin turnos",JOptionPane.INFORMATION_MESSAGE);
				} else {
					StringBuilder mensaje = new StringBuilder();
					mensaje.append("Turnos de: ").append(personaEncontrada.getNombreApellidos()).append("\n\n");

					for (Turno t : listaTurnos) {
						mensaje.append("- Fecha: ").append(t.getFecha())
						.append(" (").append(t.getDia()).append(")")
						.append(" | Horario: ").append(t.getHorainicio())
						.append(" - ").append(t.getHoraFin())
						.append(" [ID: ").append(t.getId()).append("]\n");
					}

					JTextArea textArea = new JTextArea(mensaje.toString());
					textArea.setEditable(false);
					textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
					JScrollPane scrollPane = new JScrollPane(textArea);
					scrollPane.setPreferredSize(new Dimension(450, 200));

					JOptionPane.showMessageDialog(this, scrollPane, "Consulta de Turnos", JOptionPane.INFORMATION_MESSAGE);
				}
			} else {
				JOptionPane.showMessageDialog(this,"No se encontró ninguna persona con el CI: " + ciBuscar,"Error",JOptionPane.ERROR_MESSAGE);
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
			ArrayList<Persona> listaPersonas = sistema.getPersonas();
			int i = 0;

			while (i < listaPersonas.size() && personaEditar == null) {
				Persona p = listaPersonas.get(i);
				if (p.getCi() != null && p.getCi().equals(ciBuscar)) {
					personaEditar = p;
				} else {
					i++;
				}
			}

			if (personaEditar != null) {
				final Persona personaFinal = personaEditar;
				final JDialog dialogo = new JDialog(this, "Editar Persona", true);
				dialogo.setSize(400, 320);
				dialogo.setLocationRelativeTo(this);
				dialogo.setLayout(new BorderLayout());

				JPanel panelCentro = new JPanel(new GridLayout(4, 2, 10, 10));
				panelCentro.setBorder(new EmptyBorder(15, 15, 15, 15));

				panelCentro.add(new JLabel("CI (no editable):"));
				JTextField txtCi = new JTextField(personaFinal.getCi());
				txtCi.setEditable(false);
				panelCentro.add(txtCi);

				panelCentro.add(new JLabel("Nombre y Apellidos:"));
				final JTextField txtNombre = new JTextField(personaFinal.getNombreApellidos());
				panelCentro.add(txtNombre);

				panelCentro.add(new JLabel("Tipo:"));
				final JComboBox<String> cbTipo = new JComboBox<String>(new String[] { "Estudiante", "Trabajador" });
				if (personaFinal instanceof Trabajador) {
					cbTipo.setSelectedItem("Trabajador");
				} else {
					cbTipo.setSelectedItem("Estudiante");
				}
				panelCentro.add(cbTipo);

				panelCentro.add(new JLabel("Disponibilidad:"));
				final JComboBox<String> cbDisp = new JComboBox<String>(new String[] { "S", "N" });
				cbDisp.setSelectedItem(personaFinal.getDisponibilidad() ? "S" : "N");
				panelCentro.add(cbDisp);

				JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
				JButton btnGuardar = new JButton("Guardar");
				JButton btnCancelar = new JButton("Cancelar");

				btnGuardar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							String nuevoNombre = txtNombre.getText().trim();
							if (nuevoNombre.isEmpty()) {
								throw new IllegalArgumentException("El nombre no puede estar vacío");
							}
							char nuevaDisp = cbDisp.getSelectedItem().toString().charAt(0);
							String nuevoTipo = cbTipo.getSelectedItem().toString();

							boolean eraTrabajador = (personaFinal instanceof Trabajador);
							boolean esTrabajador = nuevoTipo.equals("Trabajador");

							personaFinal.setNombreApellidos(nuevoNombre);
							personaFinal.setDisponibilidad(nuevaDisp);

							if (eraTrabajador != esTrabajador) {
								Persona nuevaPersona;
								if (esTrabajador) {
									nuevaPersona = new Trabajador(
											personaFinal.getCi(),
											nuevoNombre,
											personaFinal.getSexo(),
											nuevaDisp,
											null,
											LocalDate.now().plusDays(10),
											"Ninguno");
								} else {
									nuevaPersona = new Estudiante(
											personaFinal.getCi(),
											nuevoNombre,
											personaFinal.getSexo(),
											nuevaDisp);
								}

								if (personaFinal.getTurnos() != null && nuevaPersona.getTurnos() != null) {
									nuevaPersona.getTurnos().addAll(personaFinal.getTurnos());
								}

								ArrayList<Persona> personas = sistema.getPersonas();
								int j = 0;
								boolean reemplazado = false;
								while (j < personas.size() && !reemplazado) {
									if (personas.get(j).getCi() != null && personas.get(j).getCi().equals(personaFinal.getCi())) {
										personas.set(j, nuevaPersona);
										reemplazado = true;
									} else {
										j++;
									}
								}
							}

							dialogo.dispose();
							mostrarTodasLasPersonas();
						} catch (Exception ex) {
							JOptionPane.showMessageDialog(dialogo, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				});

				btnCancelar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dialogo.dispose();
					}
				});

				panelBotones.add(btnGuardar);
				panelBotones.add(btnCancelar);

				dialogo.add(panelCentro, BorderLayout.CENTER);
				dialogo.add(panelBotones, BorderLayout.SOUTH);
				dialogo.setVisible(true);
			}
		}
	}


	// MÉTODO FALTANTE: Eliminar persona
	private void eliminarPersonaSeleccionada() {
		int filaSeleccionada = tabla.getSelectedRow();
		if (filaSeleccionada == -1) {
			JOptionPane.showMessageDialog(this, "Por favor, seleccione una persona de la tabla primero.", "Aviso", JOptionPane.WARNING_MESSAGE);

		}else{

			String ciBuscar = (String) tabla.getValueAt(filaSeleccionada, 3);
			int confirm = JOptionPane.showConfirmDialog(this,"¿Seguro que desea eliminar a la persona con CI " + ciBuscar + "?","Confirmar eliminación",JOptionPane.YES_NO_OPTION);

			if (confirm == JOptionPane.YES_OPTION) {
				boolean eliminado = false;
				ArrayList<Persona> personas = sistema.getPersonas();
				int i=0;
				while(i<personas.size() && !eliminado){
					Persona p = personas.get(i);


					if (p.getCi() != null && p.getCi().equals(ciBuscar)) {
						personas.remove(i);
						eliminado = true;
					}
					else{
						i++;
					}
				} 
				if(eliminado){

					mostrarTodasLasPersonas();
					JOptionPane.showMessageDialog(this, "Persona eliminada correctamente.");
				} else {
					JOptionPane.showMessageDialog(this, "No se pudo eliminar la persona.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	// MÉTODO FALTANTE: Registrar persona
	private void abrirFormularioRegistro() {
		final JDialog dialogo = new JDialog(this, "Registrar Persona", true);
		dialogo.setSize(420, 380);
		dialogo.setLocationRelativeTo(this);
		dialogo.setLayout(new BorderLayout());

		JPanel panelCentro = new JPanel(new GridLayout(7, 2, 8, 8));
		panelCentro.setBorder(new EmptyBorder(15, 15, 15, 15));

		final JComboBox<String> cbTipo = new JComboBox<String>(new String[] { "Estudiante", "Trabajador" });
		final JTextField txtCi = new JTextField();
		final JTextField txtNombre = new JTextField();
		final JComboBox<String> cbSexo = new JComboBox<String>(new String[] { "M", "F" });
		final JComboBox<String> cbDisp = new JComboBox<String>(new String[] { "S", "N" });
		final JTextField txtMotivo = new JTextField("Ninguno");
		final JTextField txtFechaVuelta = new JTextField(LocalDate.now().plusDays(10).toString());

		panelCentro.add(new JLabel("Tipo:"));
		panelCentro.add(cbTipo);
		panelCentro.add(new JLabel("CI (11 dígitos):"));
		panelCentro.add(txtCi);

		panelCentro.add(new JLabel("Nombre y Apellidos:"));
		panelCentro.add(txtNombre);
		panelCentro.add(new JLabel("Sexo:"));
		panelCentro.add(cbSexo);
		panelCentro.add(new JLabel("Disponibilidad:"));
		panelCentro.add(cbDisp);
		panelCentro.add(new JLabel("Motivo Licencia (Trabajador):"));
		panelCentro.add(txtMotivo);
		panelCentro.add(new JLabel("Fecha Vuelta yyyy-MM-dd (Trab.):"));
		panelCentro.add(txtFechaVuelta);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton btnGuardar = new JButton("Registrar");
		JButton btnCancelar = new JButton("Cancelar");

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String tipo = cbTipo.getSelectedItem().toString();
					String ci = txtCi.getText().trim();
					String nombre = txtNombre.getText().trim();
					char sexo = cbSexo.getSelectedItem().toString().charAt(0);
					char disp = cbDisp.getSelectedItem().toString().charAt(0);

					Persona nueva;
					if (tipo.equals("Estudiante")) {
						nueva = new Estudiante(ci, nombre, sexo, disp);
					} else {
						LocalDate fechaVuelta = LocalDate.parse(txtFechaVuelta.getText().trim());
						String motivo = txtMotivo.getText().trim();
						nueva = new Trabajador(ci, nombre, sexo, disp, null, fechaVuelta, motivo);
					}

					sistema.agregarPersona(nueva);
					dialogo.dispose();
					mostrarTodasLasPersonas();
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(dialogo, "Error: " + ex.getMessage(), "Error al registrar", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialogo.dispose();
			}
		});

		panelBotones.add(btnGuardar);
		panelBotones.add(btnCancelar);

		dialogo.add(panelCentro, BorderLayout.CENTER);
		dialogo.add(panelBotones, BorderLayout.SOUTH);
		dialogo.setVisible(true);
	}

	// MÉTODOS FALTANTES DE REPORTES
	private void reporte1() {
		String idStr = JOptionPane.showInputDialog(this, "Ingrese el ID de la guardia para ver mujeres en sábado:");
		if (idStr == null || idStr.trim().isEmpty()) return;
		try {
			int id = Integer.parseInt(idStr.trim());
			ArrayList<Estudiante> lista = sistema.mujeresGuardiaSabado(id);
			mostrar("Mujeres en guardia sábado (ID " + id + ")", lista);
			if (lista.isEmpty()) {
				JOptionPane.showMessageDialog(this, "No hay mujeres en guardia sábado para ese ID.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID inválido", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void reporte2() {
		String idStr = JOptionPane.showInputDialog(this, "Ingrese el ID de la guardia para ver estudiantes con 2 festivos:");
		if (idStr == null || idStr.trim().isEmpty()) return;
		try {
			int id = Integer.parseInt(idStr.trim());
			ArrayList<Estudiante> lista = sistema.estudiantesDosFestivos(id);
			mostrar("Estudiantes con 2 festivos (ID " + id + ")", lista);
			if (lista.isEmpty()) {
				JOptionPane.showMessageDialog(this, "No hay estudiantes con 2 festivos para ese ID.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID inválido", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void reporte3() {
		ArrayList<Trabajador> lista = sistema.entrarFinMes();
		mostrar("Trabajadores de fin de mes", lista);
		if (lista.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay trabajadores que cumplan el criterio de fin de mes.");
		}
	}

	private void reporte4() {
		String dia = JOptionPane.showInputDialog(this, "Ingrese el día (Lunes, Martes, ..., Sabado, Domingo):");
		if (dia == null || dia.trim().isEmpty()) return;
		ArrayList<Estudiante> lista = sistema.masGuardiaDia(dia.trim());
		mostrar("Estudiantes con más guardias el " + dia, lista);
		if (lista.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes con guardias ese día.");
		}
	}
}
