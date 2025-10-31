import java.util.List;
import java.util.ArrayList;

public class exerciseFileSystem {
    public static void main(String[] args) {
        
       
        Archivo f1 = new Archivo("documento.txt", 100);
        Archivo f2 = new Archivo("imagen.jpg", 500);
        Archivo f3 = new Archivo("script.js", 50);

       
        Folder subCarpeta = new Folder("Mis Scripts");
        subCarpeta.add(f3); 

        Folder raiz = new Folder("Mi Disco C");
        raiz.add(f1); 
        raiz.add(f2); 
        raiz.add(subCarpeta);

        
        System.out.println("Tamaño de f1: " + f1.size()); 
        System.out.println("Tamaño de subCarpeta: " + subCarpeta.size()); 
        System.out.println("Tamaño TOTAL de la raíz: " + raiz.size()); 
}
}
