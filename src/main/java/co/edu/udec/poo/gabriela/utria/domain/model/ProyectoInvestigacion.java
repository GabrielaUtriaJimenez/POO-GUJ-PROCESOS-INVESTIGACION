package co.edu.udec.poo.gabriela.utria.domain.model;

import java.util.ArrayList;
import java.util.List;

public class ProyectoInvestigacion {

    private String titulo;
    private String estado;
    private boolean esColaborativo;
    private List<ActividadInvestigacion> actividades;
    private List<Investigador> investigadores;

    // Constructor por defecto
    public ProyectoInvestigacion() {
        this.titulo = "";
        this.estado = "";
        this.esColaborativo = false;
        this.actividades = new ArrayList<>();
        this.investigadores = new ArrayList<>();
    }

    public ProyectoInvestigacion(String titulo, String estado, boolean esColaborativo) {
        this.titulo = titulo;
        this.estado = estado;
        this.esColaborativo = esColaborativo;
        this.actividades = new ArrayList<>();
        this.investigadores = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isEsColaborativo() {
        return esColaborativo;
    }

    public void setEsColaborativo(boolean esColaborativo) {
        this.esColaborativo = esColaborativo;
    }

    public List<ActividadInvestigacion> getActividades() {
        return actividades;
    }

    public void setActividades(List<ActividadInvestigacion> actividades) {
        this.actividades = actividades;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    public void setInvestigadores(List<Investigador> investigadores) {
        this.investigadores = investigadores;
    }

    public void agregarActividad(ActividadInvestigacion actividad) {
        this.actividades.add(actividad);
    }

    public void agregarInvestigador(Investigador investigador) {
        this.investigadores.add(investigador);
    }

    @Override
    public String toString() {
        return "ProyectoInvestigacion{" +
                "titulo='" + titulo + '\'' +
                ", estado='" + estado + '\'' +
                ", esColaborativo=" + esColaborativo +
                ", cantidadActividades=" + actividades.size() +
                ", cantidadInvestigadores=" + investigadores.size() +
                '}';
    }
}
