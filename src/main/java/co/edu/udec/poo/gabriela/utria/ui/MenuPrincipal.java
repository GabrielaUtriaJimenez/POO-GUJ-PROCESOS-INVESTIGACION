package co.edu.udec.poo.gabriela.utria.ui;

import co.edu.udec.poo.gabriela.utria.domain.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private Scanner scanner = new Scanner(System.in);

    // listas para guardar los objetos en memoria
    private List<GrupoEmpresarial> gruposEmpresariales = new ArrayList<>();
    private List<InstitucionEducativa> instituciones = new ArrayList<>();
    private List<GrupoInvestigacion> gruposInvestigacion = new ArrayList<>();
    private List<Investigador> investigadores = new ArrayList<>();
    private List<ProyectoInvestigacion> proyectos = new ArrayList<>();
    private List<ActividadInvestigacion> actividades = new ArrayList<>();
    private List<ProductoInvestigacion> productos = new ArrayList<>();
    private List<Recurso> recursos = new ArrayList<>();

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n MENÚ PRINCIPAL ");
            System.out.println("1. Crear Grupo Empresarial");
            System.out.println("2. Crear Institución Educativa");
            System.out.println("3. Crear Grupo de Investigación");
            System.out.println("4. Crear Investigador");
            System.out.println("5. Crear Proyecto de Investigación");
            System.out.println("6. Crear Actividad de Investigación");
            System.out.println("7. Crear Producto de Investigación");
            System.out.println("8. Crear Recurso");
            System.out.println("9. Listar todos los objetos");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> crearGrupoEmpresarial();
                case 2 -> crearInstitucion();
                case 3 -> crearGrupoInvestigacion();
                case 4 -> crearInvestigador();
                case 5 -> crearProyecto();
                case 6 -> crearActividad();
                case 7 -> crearProducto();
                case 8 -> crearRecurso();
                case 9 -> listarTodo();
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    // estos son los metodos de creacion

    private void crearGrupoEmpresarial() {
        System.out.print("Nombre del Grupo Empresarial: ");
        String nombre = scanner.nextLine();
        System.out.print("Fondos invertidos: ");
        double fondos = scanner.nextDouble();
        scanner.nextLine();

        GrupoEmpresarial grupo = new GrupoEmpresarial(nombre, fondos);
        gruposEmpresariales.add(grupo);
        System.out.println("Grupo Empresarial creado correctamente.");
    }

    private void crearInstitucion() {
        System.out.print("Nombre de la Institución: ");
        String nombre = scanner.nextLine();
        System.out.print("Tipo (Privada/Semi-privada): ");
        String tipo = scanner.nextLine();
        System.out.print("Nivel de formación: ");
        String nivel = scanner.nextLine();

        InstitucionEducativa inst = new InstitucionEducativa(nombre, tipo, nivel);
        instituciones.add(inst);
        System.out.println("Institución creada correctamente.");
    }

    private void crearGrupoInvestigacion() {
        System.out.print("Nombre del Grupo de Investigación: ");
        String nombre = scanner.nextLine();
        System.out.print("Línea de investigación: ");
        String linea = scanner.nextLine();
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();

        GrupoInvestigacion grupo = new GrupoInvestigacion(nombre, linea, categoria);
        gruposInvestigacion.add(grupo);
        System.out.println("Grupo de Investigación creado correctamente.");
    }

    private void crearInvestigador() {
        System.out.print("Nombre del Investigador: ");
        String nombre = scanner.nextLine();
        System.out.print("Tipo (Docente/Estudiante/Egresado): ");
        String tipo = scanner.nextLine();
        System.out.print("Categoría Colciencias: ");
        String categoria = scanner.nextLine();
        System.out.print("Afiliación: ");
        String afiliacion = scanner.nextLine();

        Investigador inv = new Investigador(nombre, tipo, categoria, afiliacion);
        investigadores.add(inv);
        System.out.println("Investigador creado correctamente.");
    }

    private void crearProyecto() {
        System.out.print("Título del Proyecto: ");
        String titulo = scanner.nextLine();
        System.out.print("Estado: ");
        String estado = scanner.nextLine();
        System.out.print("¿Es colaborativo? (true/false): ");
        boolean colaborativo = scanner.nextBoolean();
        scanner.nextLine();

        ProyectoInvestigacion proyecto = new ProyectoInvestigacion(titulo, estado, colaborativo);
        proyectos.add(proyecto);
        System.out.println("Proyecto creado correctamente.");
    }

    private void crearActividad() {
        System.out.print("Nombre de la Actividad: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();

        ActividadInvestigacion actividad = new ActividadInvestigacion(nombre, descripcion);
        actividades.add(actividad);
        System.out.println("Actividad creada correctamente.");
    }

    private void crearProducto() {
        System.out.print("Nombre del Producto: ");
        String nombre = scanner.nextLine();
        System.out.print("Tipo (Artículo/Patente/Software...): ");
        String tipo = scanner.nextLine();
        System.out.print("Categoría (A/B/C/D...): ");
        String categoria = scanner.nextLine();
        System.out.print("Puntos: ");
        int puntos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Fecha de publicación: ");
        String fecha = scanner.nextLine();
        System.out.print("Estado: ");
        String estado = scanner.nextLine();

        ProductoInvestigacion producto = new ProductoInvestigacion(nombre, tipo, categoria, puntos, fecha, estado);
        productos.add(producto);
        System.out.println("Producto creado correctamente.");
    }

    private void crearRecurso() {
        System.out.print("Tipo de Recurso: ");
        String tipo = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("¿Está disponible? (true/false): ");
        boolean disponible = scanner.nextBoolean();
        scanner.nextLine();

        Recurso recurso = new Recurso(tipo, descripcion, disponible);
        recursos.add(recurso);
        System.out.println("Recurso creado correctamente.");
    }

    // metodo para listar

    private void listarTodo() {
        System.out.println("\n GRUPOS EMPRESARIALES");
        gruposEmpresariales.forEach(System.out::println);

        System.out.println("\n INSTITUCIONES");
        instituciones.forEach(System.out::println);

        System.out.println("\nGRUPOS DE INVESTIGACIÓN");
        gruposInvestigacion.forEach(System.out::println);

        System.out.println("\n INVESTIGADORES");
        investigadores.forEach(System.out::println);

        System.out.println("\nPROYECTOS");
        proyectos.forEach(System.out::println);

        System.out.println("\nACTIVIDADES");
        actividades.forEach(System.out::println);

        System.out.println("\nPRODUCTOS");
        productos.forEach(System.out::println);

        System.out.println("\n RECURSOS ");
        recursos.forEach(System.out::println);
    }
}
