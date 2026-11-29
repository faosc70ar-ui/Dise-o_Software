package ejercicio_7;
import java.util.LinkedList;

public class ColaImpresion {
    private static ColaImpresion instancia;
    private LinkedList<Documento> documentos;

    private ColaImpresion(){
        documentos = new LinkedList<>();
    }


    public synchronized static ColaImpresion getInstancia(){
        if(instancia == null){
            instancia = new ColaImpresion();
        }
        return instancia;
    }


    public synchronized void encolarDocumento(Documento d){
        documentos.add(d);
        System.out.println("Documento agregado a la cola de impresion");
    }


    public synchronized void procesarDocumento(){
        Documento d = null;
        if(!documentos.isEmpty()) {
            while (!documentos.isEmpty()) {
                d = documentos.poll();
                System.out.println("imprimiendo el documento: " + d.getNombreArchivo() + " de " + d.getAutor());
            }
        }else {
            System.out.println("no hay documentos en la cola de impresion");
        }
    }
}
