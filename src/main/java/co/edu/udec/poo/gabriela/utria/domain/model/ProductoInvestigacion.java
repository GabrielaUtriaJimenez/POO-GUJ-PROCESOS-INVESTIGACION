package co.edu.udec.poo.gabriela.utria.domain.model;

public class ProductoInvestigacion {

    private String nombre;
    private String tipo;                // Artículo, Patente, Software, etc.
    private String categoria;           // A, B, C, D...
    private int puntos;
    private String fechaPublicacion;
    private String estado;

    public ProductoInvestigacion() {
        this.nombre = "";
        this.tipo = "";
        this.categoria = "";
        this.puntos = 0;
        this.fechaPublicacion = "";
        this.estado = "";
    }

    public ProductoInvestigacion(String nombre, String tipo, String categoria, int puntos, String fechaPublicacion, String estado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.categoria = categoria;
        this.puntos = puntos;
        this.fechaPublicacion = fechaPublicacion;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "ProductoInvestigacion{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", categoria='" + categoria + '\'' +
                ", puntos=" + puntos +
                ", fechaPublicacion='" + fechaPublicacion + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
