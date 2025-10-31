import java.util.List;
import java.util.ArrayList;

abstract class FileSystemComponent {
    protected String nombre; 

    public FileSystemComponent(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    
    public abstract double size();

   
    public void add(FileSystemComponent comp) {
        throw new UnsupportedOperationException();
    }

    public void remove(FileSystemComponent comp) {
        throw new UnsupportedOperationException();
    }
}