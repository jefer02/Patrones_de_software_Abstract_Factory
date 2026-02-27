// ================================================================
//  FAMILIA 3 — PORTÁTIL
// ================================================================

public class BateriaPortatil implements Bateria {
    @Override
    public String getTipo() { return "Polímero de Litio (LiPo)"; }

    @Override
    public int getCapacidadWh() { return 500; }

    @Override
    public String describir() {
        return String.format("[Batería Portátil] Tipo: %s | Capacidad: %d Wh | "
                + "Peso: 1.2 kg | USB-C 100W integrado", getTipo(), getCapacidadWh());
    }
}
