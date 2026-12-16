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

        if (personas == null) return;

        for (Persona p : personas) {
            if (p == null) continue;

            String nombreCompleto = p.getNombreApellidos() != null ? p.getNombreApellidos().trim() : "";
            String[] partes = nombreCompleto.split("\\s+");
            String nombre = "";
            String ap1 = "";
            String ap2 = "";

            if (partes.length >= 3) {
                ap2 = partes[partes.length - 1];
                ap1 = partes[partes.length - 2];

StringBuilder sb = new StringBuilder();
                for (int i = 0; i < partes.length - 2; i++) {
                    sb.append(i == 0 ? "" : " ").append(partes[i]);
                }
                nombre = sb.toString();
            } else if (partes.length == 2) {
                nombre = partes[0];
                ap1 = partes[1];
            } else if (partes.length == 1) {
                nombre = partes[0];
            }

            String sexo = (p.getSexo() == 'F' || p.getSexo() == 'f') ? "Mujer" : "Hombre";
            String tipo = (p instanceof Trabajador) ? "Trabajador" : "Estudiante";
            String ci = p.getCi() != null ? p.getCi() : "";

            addRow(new Object[] { nombre, ap1, ap2, ci, sexo, tipo });
        }
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}