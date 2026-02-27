// ================================================================
//  FAMILIA 1 — RESIDENCIAL
// ================================================================

public class BateriaResidencial implements Bateria {
    @Override
    public String getTipo() { return "Litio (LiFePO4)"; }

    @Override
    public int getCapacidadWh() { return 10_000; }

    @Override
    public String describir() {
        return String.format("[Batería Residencial] Tipo: %s | Capacidad: %d Wh | "
                + "Ciclos: ~6,000 | Segura para uso interior", getTipo(), getCapacidadWh());
    }
}
