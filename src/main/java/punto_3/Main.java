package punto_3;

import javax.swing.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {

                                        /*Los try los hice para probar*/

        Reporte r1 = new ReporteSinSobrescritura(new Report("Este es un reporte que no permite sobrescribir."));
        try {
            r1.exportar(new File("reporte_sin_sobrescribir.txt"));
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        Reporte r2 = new ReporteConSobrescritura(new Report("Este reporte sí permite sobrescribir."));
        try {
            r2.exportar(new File("reporte_con_sobrescritura.txt"));
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    }
}
