package punto_3;

import java.io.File;

public class ReporteSinSobrescritura extends ReportDecorator {

    public ReporteSinSobrescritura(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void exportar(File file) {
        if (file.exists()) {
            throw new IllegalArgumentException("El archivo ya existe...");
        }
        super.exportar(file);
    }
}
