//Interfaz común para los canales de aviso: incluye el porcentaje de rebaja para que cada uno decida cómo mostrarlo
public interface ObservadorPrecio{
    void actualizar(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja);
}