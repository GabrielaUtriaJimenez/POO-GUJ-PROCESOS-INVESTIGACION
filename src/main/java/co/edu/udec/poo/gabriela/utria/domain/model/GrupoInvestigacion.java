package co.edu.udec.poo.gabriela.utria.domain.model;

import java.util.ArrayList;
import java.util.List;

public class GrupoInvestigacion {

    private String nombre;
    private String lineaInvestigacion;
    private String categoria;
    private List<Investigador> investigadores;
    private List<ProyectoInvestigacion> proyectos;

    // defecto
    public GrupoInvestigacion() {
        this.nombre = "";
        this.lineaInvestigacion = "";
        this.categoria = "";
        this.investigadores = new ArrayList<>();
        this.proyectos = new ArrayList<>();
    }

    // parametrizado
    public GrupoInvestigacion(String nombre, String lineaInvestigacion, String categoria) {
        this.nombre = nombre;
        this.lineaInvestigacion = lineaInvestigacion;
        this.categoria = categoria;
        this.investigadores = new ArrayList<>();
        this.proyectos = new ArrayList<>();
    }

    // getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLineaInvestigacion() {
        return lineaInvestigacion;
    }

    public void setLineaInvestigacion(String lineaInvestigacion) {
        this.lineaInvestigacion = lineaInvestigacion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    public void setInvestigadores(List<Investigador> investigadores) {
        this.investigadores = investigadores;
    }

    public List<ProyectoInvestigacion> getProyectos() {
        return proyectos;
    }

    public void setProyectos(List<ProyectoInvestigacion> proyectos) {
        this.proyectos = proyectos;
    }

    // metodos para agregar
    public void agregarInvestigador(Investigador investigador) {
        this.investigadores.add(investigador);
    }

    public void agregarProyecto(ProyectoInvestigacion proyecto) {
        this.proyectos.add(proyecto);
    }

    @Override
    public String toString() {
        return "GrupoInvestigacion{" +
                "nombre='" + nombre + '\'' +
                ", lineaInvestigacion='" + lineaInvestigacion + '\'' +
                ", categoria='" + categoria + '\'' +
                ", cantidadInvestigadores=" + investigadores.size() +
                ", cantidadProyectos=" + proyectos.size() +
                '}';
    }
}