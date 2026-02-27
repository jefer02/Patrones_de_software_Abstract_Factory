// ================================================================
//  FAMILIA 2 — INDUSTRIAL
// ================================================================

public class BateriaIndustrial implements Bateria {
    @Override
    public String getTipo() { return "AGM (Plomo-Ácido sellado)"; }

    @Override
    public int getCapacidadWh() { return 100_000; }

    @Override
    public String describir() {
        return String.format("[Batería Industrial] Tipo: %s | Capacidad: %d Wh | "
                + "Banco de 48V | Tolerante a descargas profundas", getTipo(), getCapacidadWh());
    }
}
