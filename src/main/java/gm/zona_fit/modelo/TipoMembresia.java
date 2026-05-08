package gm.zona_fit.modelo;

public enum TipoMembresia {
    MENSUAL("Mensual"),
    ANUAL("Anual");

    private final String etiqueta;
    private TipoMembresia(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
