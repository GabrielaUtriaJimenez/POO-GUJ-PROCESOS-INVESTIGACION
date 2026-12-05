package co.edu.udec.poo.gabriela.utria.domain.model;

import java.util.ArrayList;
import java.util.List;

public class InstitucionEducativa {

    private String nombre;
    private String tipo;               // Privada o Semi-privada
    private String nivelFormacion;     // Técnica, Tecnológica, Universitaria, etc.
    private List<GrupoInvestigacion> gruposInvestigacion;

    public InstitucionEducativa() {
        this.nombre = "";
        this.tipo = "";
        this.nivelFormacion = "";
        this.gruposInvestigacion = new ArrayList<>();
    }

    public InstitucionEducativa(String nombre, String tipo, String nivelFormacion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivelFormacion = nivelFormacion;
        this.gruposInvestigacion = new ArrayList<>();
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

    public String getNivelFormacion() {
        return nivelFormacion;
    }

    public void setNivelFormacion(String nivelFormacion) {
        this.nivelFormacion = nivelFormacion;
    }

    public List<GrupoInvestigacion> getGruposInvestigacion() {
        return gruposInvestigacion;
    }

    public void setGruposInvestigacion(List<GrupoInvestigacion> gruposInvestigacion) {
        this.gruposInvestigacion = gruposInvestigacion;
    }

    public void agregarGrupoInvestigacion(GrupoInvestigacion grupo) {
        this.gruposInvestigacion.add(grupo);
    }

    @Override
    public String toString() {
        return "InstitucionEducativa{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", nivelFormacion='" + nivelFormacion + '\'' +
                ", cantidadGrupos=" + gruposInvestigacion.size() +
                '}';
    }
}
