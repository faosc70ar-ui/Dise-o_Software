package ejercicio_4;
public class CreadorPDF extends CreadorComprobante {
 protected Generador crearGenerador(){return new FacturaPDF();}
}
