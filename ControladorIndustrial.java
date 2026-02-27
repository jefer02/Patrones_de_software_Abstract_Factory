public class ControladorIndustrial implements Controlador {
    @Override
    public String getTipo() { return "Controlador MPPT Industrial"; }

    @Override
    public String getProtocolo() { return "MPPT"; }

    @Override
    public String describir() {
        return String.format("[Controlador Industrial] Tipo: %s | Protocolo: %s | "
                + "Corriente máx: 200A | Telemetría 4G | Redundancia dual", getTipo(), getProtocolo());
    }
}
