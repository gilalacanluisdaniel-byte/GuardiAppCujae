package interfaz;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;

import logica.Estudiante;
import logica.Persona;
import logica.Sistema;
import logica.Trabajador;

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
        
        crearMenu();
        crearBarraHerramientas(); // Barra con botones visuales

        JPanel contenido = new JPanel(new BorderLayout(0, 8));
        contenido.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contenido);

        lblTitulo = new JLabel("Seleccione una opción en los botones de arriba");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 14));
        contenido.add(lblTitulo, BorderLayout.NORTH);

        tabla = new JTable(new Tabla(new ArrayList<Persona>()));
        tabla.setRowHeight(22);
        tabla.getTableHeader().setReorderingAllowed(false);
        contenido.add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    //  Barra con botones visuales
    private void crearBarraHerramientas() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton btnPersonas = new JButton(" Ver Personas");
        btnPersonas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarTodasLasPersonas();
            }
        });
        
        JButton btnTurnos = new JButton(" Turnos");
        btnTurnos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarTurnos();
            }
        });
        
        JButton btnReportes = new JButton(" Reportes");
        btnReportes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String[] opciones = {"Mujeres guardia sábado", "Estudiantes 2 festivos", "Trabajadores fin de mes", "Más guardias un día"};
                int seleccion = JOptionPane.showOptionDialog(Principal.this, "Seleccione el reporte:", "Reportes",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);
                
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
        toolBar.add(btnTurnos);
        toolBar.addSeparator();
        toolBar.add(btnReportes);

        add(toolBar, BorderLayout.NORTH); 
    }

    // logica tabla
    private void mostrar(String titulo, List<? extends Persona> lista) {
        lblTitulo.setText(titulo);
        tabla.setModel(new Tabla(lista));
    }

    private void mostrarTodasLasPersonas() {
        mostrar("Todas las Personas Registradas", sistema.getPersonas());
    }

    private void mostrarTrabajadores() {
        ArrayList<Persona> lista = new ArrayList<Persona>();
        for (Persona p : sistema.getPersonas()) {
            if (p instanceof Trabajador) {
                lista.add(p);
            }
        }
        mostrar("Trabajadores", lista);
    }

    private void mostrarEstudiantes() {
        ArrayList<Persona> lista = new ArrayList<Persona>();
        for (Persona p : sistema.getPersonas()) {
            if (p instanceof Estudiante) {
                lista.add(p);
            }
        }
        mostrar("Estudiantes", lista);
    }

    // logica boton turno
    private void mostrarTurnos() {
        String nombre = JOptionPane.showInputDialog(this, "Ingrese el nombre de la persona para ver su turno:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            lblTitulo.setText("Turno de: " + nombre);
            
            JOptionPane.showMessageDialog(this, "Mostrando turnos de " + nombre + " (Aquí conectas tu lógica de turnos)");
        }
    }

    //menu superior
    private void crearMenu() {
        JMenuBar barra = new JMenuBar();

        JMenuItem mnTrabajador = new JMenuItem("Trabajador");
        mnTrabajador.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarTrabajadores();
            }
        });

        JMenuItem mnEstudiante = new JMenuItem("Estudiante");
        mnEstudiante.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarEstudiantes();
            }
        });

        JMenu mnReportes = new JMenu("Reportes");
        
        JMenuItem r1 = new JMenuItem("Mujeres que hicieron guardia los sábados");
        r1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reporte1();
            }
        });
        
        JMenuItem r2 = new JMenuItem("Estudiantes con guardia en dos días festivos");
        r2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reporte2();
            }
        });
        
        JMenuItem r3 = new JMenuItem("Trabajadores que se incorporan a fin de mes");
        r3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reporte3();
            }
        });
        
        JMenuItem r4 = new JMenuItem("Estudiantes con más guardias en un día");
       r4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reporte4();
            }
        });

        mnReportes.add(r1);
        mnReportes.add(r2);
        mnReportes.add(r3);
        mnReportes.add(r4);

        barra.add(mnTrabajador);
        barra.add(mnEstudiante);
        barra.add(mnReportes);
        setJMenuBar(barra);
    }

    // reportes
    private Integer pedirIdGuardia() {
        String texto = JOptionPane.showInputDialog(this, "Identificador de la guardia:", "Reporte", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) return null;
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El identificador debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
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