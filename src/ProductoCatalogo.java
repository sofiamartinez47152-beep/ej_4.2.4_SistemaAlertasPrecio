import java.util.ArrayList;
import java.util.List;

public class ProductoCatalogo{
    //Atributos privados para proteger el precio contra cambios directos desde afuera
    private String nombre;
    private double precioActual;
    private List<ObservadorPrecio> canales;
    public ProductoCatalogo(String nombre, double precioInicial){
        this.nombre = nombre;
        this.precioActual = precioInicial;
        this.canales = new ArrayList<>();
    }
    public void suscribir(ObservadorPrecio canal){
        if(canal != null && !canales.contains(canal)){
            canales.add(canal);
        }
    }
    public void desuscribir(ObservadorPrecio canal){
        canales.remove(canal);
    }
    //Avisa a todos los canales vinculados a este producto
    private void notificar(double precioAnterior, double porcentajeRebaja){
        for(ObservadorPrecio canal : new ArrayList<>(canales)){
            canal.actualizar(nombre, precioAnterior, precioActual, porcentajeRebaja);
        }
    }
    //Operación del catálogo para modificar el precio de forma controlada
    public void actualizarPrecio(double nuevoPrecio){
        //Protejo el valor comercial contra precios negativos o cero
        if(nuevoPrecio <= 0){
            System.out.println("\n[Catálogo] Error: el precio debe ser mayor a 0.");
            return;
        }
        double precioAnterior = this.precioActual;
        this.precioActual = nuevoPrecio;
        System.out.printf("\n[Catálogo] '%s' actualizado: de $%.2f a $%.2f%n", nombre, precioAnterior, nuevoPrecio);
        //Regla condicional: solo notifico si el precio bajó
        if(nuevoPrecio < precioAnterior){
            double porcentajeRebaja = ((precioAnterior - nuevoPrecio) / precioAnterior) * 100;
            notificar(precioAnterior, porcentajeRebaja);
        }
    }
    //Getters de solo lectura
    public String getNombre(){
        return nombre;
    }
    public double getPrecioActual(){
        return precioActual;
    }
}