public class InversorIndustrial implements Inversor {
    @Override
    public String getTipo() { return "Trifásico On-Grid"; }

    @Override
    public int getPotenciaW() { return 100_000; }

    @Override
    public String describir() {
        return String.format("[Inversor Industrial] Tipo: %s | Potencia: %d W | "
                + "Eficiencia: 98.5%% | Protección IP65 | SCADA compatible", getTipo(), getPotenciaW());
    }
}
