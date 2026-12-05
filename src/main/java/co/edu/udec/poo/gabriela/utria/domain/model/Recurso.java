package co.edu.udec.poo.gabriela.utria.domain.model;

public class Recurso {

    private String tipo;            // Personal, Monetario, Tecnológico, etc.
    private String descripcion;
    private boolean disponible;

    public Recurso() {
        this.tipo = "";
        this.descripcion = "";
        this.disponible = true;
    }

    public Recurso(String tipo, String descripcion, boolean disponible) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.disponible = disponible;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Recurso{" +
                "tipo='" + tipo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", disponible=" + disponible +
                '}';
    }
}
