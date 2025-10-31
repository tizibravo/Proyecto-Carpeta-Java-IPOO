import java.util.List;
import java.util.ArrayList;

class Archivo extends FileSystemComponent {
    private double peso;

    public Archivo(String nombre, double peso) {
        super(nombre);
        this.peso = peso;
    }

  
    @Override
    public double size() {
       
        return this.peso;
    }
    
}