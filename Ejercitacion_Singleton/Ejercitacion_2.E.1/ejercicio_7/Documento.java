package ejercicio_7;

public class Documento {
    private String nombreArchivo;
    private String autor;

    public Documento(String nombreArchivo, String autor){
        setNombreArchivo(nombreArchivo);
        setAutor(autor);
    }

    public void setNombreArchivo(String n){
        if(n != null && !n.isBlank()){
            this.nombreArchivo = n;
        }else{
            System.out.println("nombre del archivo invalido");
        }
    }


    public void setAutor(String a){
        if(a != null && !a.isBlank()){
            this.autor = a;
        }else{
            System.out.println("nombre del autor invalido");
        }
    }


    public String getNombreArchivo(){
        return nombreArchivo;
    }


    public String getAutor(){
        return autor;
    }



}
