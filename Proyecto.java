public class Proyecto {
    private String folio;
    private String titulo;
    private String fechaInicio;
    private String fechaEstimadaTermino;
    private String estado;

    public Proyecto(String folio, String titulo, String fechaInicio, String fechaEstimadaTermino) {
        this.folio = folio;
        this.titulo = titulo;
        this.fechaInicio = fechaInicio;
        this.fechaEstimadaTermino = fechaEstimadaTermino;
        this.estado = "activo"; 
    }

    public String getFolio() {
        return folio;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaEstimadaTermino() {
        return fechaEstimadaTermino;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format("Folio: %-8s | Título: %-25s | Inicio: %-10s | Término Est.: %-10s | Estado: %s",
                folio, titulo, fechaInicio, fechaEstimadaTermino, estado.toUpperCase());
    }
}