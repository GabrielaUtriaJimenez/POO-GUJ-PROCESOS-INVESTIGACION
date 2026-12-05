package co.edu.udec.poo.gabriela.utria.domain.model;

import java.util.ArrayList;
import java.util.List;

public class ActividadInvestigacion {

    private String nombre;
    private String descripcion;
    private List<TareaInvestigacion> tareas;
    private List<Recurso> recursos;
    private List<ProductoInvestigacion> productos;

    // defecto
    public ActividadInvestigacion() {
        this.nombre = "";
        this.descripcion = "";
        this.tareas = new ArrayList<>();
        this.recursos = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    // parametrizado
    public ActividadInvestigacion(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tareas = new ArrayList<>();
        this.recursos = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    // getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<TareaInvestigacion> getTareas() {
        return tareas;
    }

    public void setTareas(List<TareaInvestigacion> tareas) {
        this.tareas = tareas;
    }

    public List<Recurso> getRecursos() {
        return recursos;
    }

    public void setRecursos(List<Recurso> recursos) {
        this.recursos = recursos;
    }

    public List<ProductoInvestigacion> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoInvestigacion> productos) {
        this.productos = productos;
    }

    // metodos para agregar
    public void agregarTarea(TareaInvestigacion tarea) {
        this.tareas.add(tarea);
    }

    public void agregarRecurso(Recurso recurso) {
        this.recursos.add(recurso);
    }

    public void agregarProducto(ProductoInvestigacion producto) {
        this.productos.add(producto);
    }

    @Override
    public String toString() {
        return "ActividadInvestigacion{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", cantidadTareas=" + tareas.size() +
                ", cantidadRecursos=" + recursos.size() +
                ", cantidadProductos=" + productos.size() +
                '}';
    }
}
