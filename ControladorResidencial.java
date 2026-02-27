public class ControladorResidencial implements Controlador {
    @Override
    public String getTipo() { return "Controlador de Carga Residencial"; }

    @Override
    public String getProtocolo() { return "MPPT"; }

    @Override
    public String describir() {
        return String.format("[Controlador Residencial] Tipo: %s | Protocolo: %s | "
                + "Corriente máx: 40A | Pantalla LCD", getTipo(), getProtocolo());
    }
}
