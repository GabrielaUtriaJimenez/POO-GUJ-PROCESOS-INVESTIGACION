package co.edu.udec.poo.gabriela.utria.domain.model;

import java.util.ArrayList;
import java.util.List;

public class GrupoEmpresarial {

    private String nombre;
    private double fondosInvertidos;
    private List<InstitucionEducativa> instituciones;

    // defecto
    public GrupoEmpresarial() {
        this.nombre = "";
        this.fondosInvertidos = 0.0;
        this.instituciones = new ArrayList<>();
    }

    // parametrizado
    public GrupoEmpresarial(String nombre, double fondosInvertidos) {
        this.nombre = nombre;
        this.fondosInvertidos = fondosInvertidos;
        this.instituciones = new ArrayList<>();
    }

    // getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getFondosInvertidos() {
        return fondosInvertidos;
    }

    public void setFondosInvertidos(double fondosInvertidos) {
        this.fondosInvertidos = fondosInvertidos;
    }

    public List<InstitucionEducativa> getInstituciones() {
        return instituciones;
    }

    public void setInstituciones(List<InstitucionEducativa> instituciones) {
        this.instituciones = instituciones;
    }

    // metodo para agregar una institucion
    public void agregarInstitucion(InstitucionEducativa institucion) {
        this.instituciones.add(institucion);
    }

    @Override
    public String toString() {
        return "GrupoEmpresarial{" +
                "nombre='" + nombre + '\'' +
                ", fondosInvertidos=" + fondosInvertidos +
                ", cantidadInstituciones=" + instituciones.size() +
                '}';
    }
}
