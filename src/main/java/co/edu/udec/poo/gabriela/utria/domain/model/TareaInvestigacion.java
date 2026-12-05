package co.edu.udec.poo.gabriela.utria.domain.model;

public class TareaInvestigacion {

    private String descripcion;
    private int duracionEstimada;       // en horas o días
    private Investigador responsable;

    public TareaInvestigacion() {
        this.descripcion = "";
        this.duracionEstimada = 0;
        this.responsable = null;
    }

    public TareaInvestigacion(String descripcion, int duracionEstimada, Investigador responsable) {
        this.descripcion = descripcion;
        this.duracionEstimada = duracionEstimada;
        this.responsable = responsable;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracionEstimada() {
        return duracionEstimada;
    }

    public void setDuracionEstimada(int duracionEstimada) {
        this.duracionEstimada = duracionEstimada;
    }

    public Investigador getResponsable() {
        return responsable;
    }

    public void setResponsable(Investigador responsable) {
        this.responsable = responsable;
    }

    @Override
    public String toString() {
        return "TareaInvestigacion{" +
                "descripcion='" + descripcion + '\'' +
                ", duracionEstimada=" + duracionEstimada +
                ", responsable=" + (responsable != null ? responsable.getNombre() : "Sin asignar") +
                '}';
    }
}
