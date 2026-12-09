package interfaz;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import logica.Persona;
import logica.Trabajador;

public class Tabla extends DefaultTableModel {
    private static final long serialVersionUID = 1L;

    public Tabla(List<? extends Persona> personas) {
        String[] columnas = { "Nombre", "1er Apellido", "2do Apellido", "CI", "Sexo", "Tipo" };
        setColumnIdentifiers(columnas);

        for (Persona p : personas) {
            String[] partes = p.getNombreApellidos().trim().split("\\s+");
            String nombre = "";
            String ap1 = "";
            String ap2 = "";

            if (partes.length >= 3) {
                ap2 = partes[partes.length - 1];
                ap1 = partes[partes.length - 2];
                for (int i = 0; i < partes.length - 2; i++) {
                    nombre += (i == 0 ? "" : " ") + partes[i];
                }
            } else if (partes.length == 2) {
                nombre = partes[0];
                ap1 = partes[1];
            } else {
                nombre = partes[0];
            }

            String sexo = (p.getSexo() == 'F' || p.getSexo() == 'f') ? "Mujer" : "Hombre";
            String tipo = (p instanceof Trabajador) ? "Trabajador" : "Estudiante";
            addRow(new Object[] { nombre, ap1, ap2, p.getCi(), sexo, tipo });
        }
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false; 
    }
}