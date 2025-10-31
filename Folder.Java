import java.util.List;
import java.util.ArrayList;

class Folder extends FileSystemComponent {

    private List<FileSystemComponent> children = new ArrayList<>();

    public Folder(String nombre) {
        super(nombre);
    }

    
    @Override
    public double size() {
        double totalSize = 0;
    
        for (FileSystemComponent comp : this.children) {
            totalSize += comp.size();
        }
        return totalSize;
    }

  
    @Override
    public void add(FileSystemComponent comp) {
        this.children.add(comp);
    }

   
    @Override
    public void remove(FileSystemComponent comp) {
        this.children.remove(comp);
    }
}