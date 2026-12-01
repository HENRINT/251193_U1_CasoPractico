public class GestorProyectos {
    private Proyecto[] proyectos;
    private int contador;

    public GestorProyectos(int capacidadMaxima) {
        this.proyectos = new Proyecto[capacidadMaxima];
        this.contador = 0;
    }

  
    public boolean existeFolio(String folio) {
        for (int i = 0; i < contador; i++) {
            if (proyectos[i].getFolio().equalsIgnoreCase(folio)) {
                return true;
            }
        }
        return false;
    }

    
    public boolean registrarProyecto(Proyecto nuevo) {
        if (contador >= proyectos.length) {
            System.out.println("Error: Se alcanzó el límite anual de " + proyectos.length + " proyectos.");
            return false;
        }
        if (existeFolio(nuevo.getFolio())) {
            System.out.println("Error: El folio '" + nuevo.getFolio() + "' ya existe. Debe ser único.");
            return false;
        }
        proyectos[contador] = nuevo;
        contador++;
        return true;
    }

    
    public boolean actualizarEstado(String folio, String nuevoEstado) {
        for (int i = 0; i < contador; i++) {
            if (proyectos[i].getFolio().equalsIgnoreCase(folio)) {
                proyectos[i].setEstado(nuevoEstado.toLowerCase());
                return true;
            }
        }
        return false;
    }

    
    public void generarReporteActivos() {
        System.out.println("\n=== REPORTE DE PROYECTOS ACTIVOS (DIRECTOR DE CARRERA) ===");
        boolean hayActivos = false;
        for (int i = 0; i < contador; i++) {
            if (proyectos[i].getEstado().equalsIgnoreCase("activo")) {
                System.out.println(proyectos[i].toString());
                hayActivos = true;
            }
        }
        if (!hayActivos) {
            System.out.println("No hay proyectos activos registrados en este momento.");
        }
        System.out.println("==========================================================\n");
    }

    
    public void listarTodos() {
        System.out.println("\n=== TODOS LOS PROYECTOS REGISTRADOS (" + contador + "/" + proyectos.length + ") ===");
        if (contador == 0) {
            System.out.println("No hay proyectos registrados.");
        } else {
            for (int i = 0; i < contador; i++) {
                System.out.println(proyectos[i].toString());
            }
        }
        System.out.println("=====================================================\n");
    }
}