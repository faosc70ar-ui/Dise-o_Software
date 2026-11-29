package ejercicio_9;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;
public class Metricas {
 private final ConcurrentHashMap<String,LongAdder> lecturas=new ConcurrentHashMap<>();
 public void sumar(String p){lecturas.computeIfAbsent(p,k->new LongAdder()).increment();}
 public long total(String p){LongAdder a=lecturas.get(p);return a==null?0:a.sum();}
}
