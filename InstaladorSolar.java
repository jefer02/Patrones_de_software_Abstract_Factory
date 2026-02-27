// ─── CLIENTE ─────────────────────────────────────────────────
// El instalador solo conoce la interfaz PanelSolarFactory.
// No importa qué familia concreta se le inyecte (inyección de dependencias).

public class InstaladorSolar {
    private final PanelSolarFactory factory;

    public InstaladorSolar(PanelSolarFactory factory) {
        this.factory = factory;
    }

    public void instalarSistema() {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("  Instalando: " + factory.getNombreSistema());
        System.out.println("╚══════════════════════════════════════════════════╝");

        Bateria     bateria     = factory.crearBateria();
        Inversor    inversor    = factory.crearInversor();
        Controlador controlador = factory.crearControlador();

        System.out.println("  ► " + bateria.describir());
        System.out.println("  ► " + inversor.describir());
        System.out.println("  ► " + controlador.describir());

        System.out.printf("%n  Energía total almacenable : %,d Wh%n",  bateria.getCapacidadWh());
        System.out.printf("  Potencia máxima de salida : %,d W%n",     inversor.getPotenciaW());
        System.out.printf("  Protocolo de carga        : %s%n%n",      controlador.getProtocolo());
    }
}
