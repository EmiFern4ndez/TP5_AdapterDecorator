package punto_3;

import java.io.File;

public abstract class ReportDecorator implements Reporte {

    protected Reporte reporte;

    protected ReportDecorator(Reporte reporte) {
        this.reporte = reporte;
    }

    @Override
    public void exportar(File file) {
        reporte.exportar(file);
    }
}