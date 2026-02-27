public class InversorPortatil implements Inversor {
    @Override
    public String getTipo() { return "Microinversor DC-AC"; }

    @Override
    public int getPotenciaW() { return 300; }

    @Override
    public String describir() {
        return String.format("[Inversor Portátil] Tipo: %s | Potencia: %d W | "
                + "Salida: 110V/220V | Tamaño: palm-size", getTipo(), getPotenciaW());
    }
}
