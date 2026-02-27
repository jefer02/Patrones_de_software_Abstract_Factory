public class ControladorPortatil implements Controlador {
    @Override
    public String getTipo() { return "Controlador de Carga Portátil"; }

    @Override
    public String getProtocolo() { return "PWM"; }

    @Override
    public String describir() {
        return String.format("[Controlador Portátil] Tipo: %s | Protocolo: %s | "
                + "Corriente máx: 10A | Indicador LED | Plug & Play", getTipo(), getProtocolo());
    }
}
