public class Tarea {
    private String descripcion;
    private boolean completada;


    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public boolean estaCompletada() {
        return completada;
    }


    public void marcarCompletada() {
        this.completada = true;
    }


    @Override
    public String toString() {
        // Muestra [X] si está completada, [ ] si no
        return (completada ? "[X] " : "[ ] ") + descripcion;
    }
}