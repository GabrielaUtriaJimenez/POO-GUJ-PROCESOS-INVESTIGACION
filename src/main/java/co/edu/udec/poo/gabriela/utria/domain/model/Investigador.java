package co.edu.udec.poo.gabriela.utria.domain.model;

public class Investigador {

    private String nombre;
    private String tipo;                    // Docente, Estudiante o Egresado
    private String categoriaColciencias;
    private String afiliacion;

    public Investigador() {
        this.nombre = "";
        this.tipo = "";
        this.categoriaColciencias = "";
        this.afiliacion = "";
    }

    public Investigador(String nombre, String tipo, String categoriaColciencias, String afiliacion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.categoriaColciencias = categoriaColciencias;
        this.afiliacion = afiliacion;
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

    public String getCategoriaColciencias() {
        return categoriaColciencias;
    }

    public void setCategoriaColciencias(String categoriaColciencias) {
        this.categoriaColciencias = categoriaColciencias;
    }

    public String getAfiliacion() {
        return afiliacion;
    }

    public void setAfiliacion(String afiliacion) {
        this.afiliacion = afiliacion;
    }

    @Override
    public String toString() {
        return "Investigador{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", categoriaColciencias='" + categoriaColciencias + '\'' +
                ", afiliacion='" + afiliacion + '\'' +
                '}';
    }
}