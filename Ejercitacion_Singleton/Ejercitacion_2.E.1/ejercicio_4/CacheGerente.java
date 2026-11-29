package ejercicio_4;

import java.util.HashMap;

public class CacheGerente {
    private static CacheGerente instancia;
    private HashMap<String, String> usuarios;

    private CacheGerente(){
        this.usuarios = new HashMap<>();
    }


    public static CacheGerente getInstancia(){
        if(instancia == null){
            instancia = new CacheGerente();
        }
        return instancia;
    }


    public void guardar(String c, String v){
        if(this.usuarios.containsKey(c.toLowerCase())){
            System.out.println("Clave invalid (ya esta siendo usada en otro usuario)");
        }else{
            usuarios.put(c.toLowerCase(), v);
            System.out.println("usuario guardado correctamente");
        }
    }


    public String obtener(String c){
        if(!this.usuarios.containsKey(c.toLowerCase())){
            return "usuario no encontrado";
        }
        return this.usuarios.get(c.toLowerCase());
    }


    public void eliminar(String c){
        if(this.usuarios.containsKey(c.toLowerCase())){
            this.usuarios.remove(c.toLowerCase());
            System.out.println("el usuario se elimino correctamente");
        }else{
            System.out.println("usuario no encontrado");
        }
    }



    public void verificarExistencia(String c){
        String mensaje = (this.usuarios.containsKey(c.toLowerCase())) ? "no existe" : "usuario no existe";
        System.out.println(mensaje);
    }



    public void actualizar(String c, String nuevoValor){
        if(this.usuarios.containsKey(c.toLowerCase())){
            this.usuarios.put(c.toLowerCase(), nuevoValor);
            System.out.println("el usuario se actualizo correctamente");
        }else{
            System.out.println("usuario no encontrado");
        }
    }

}
