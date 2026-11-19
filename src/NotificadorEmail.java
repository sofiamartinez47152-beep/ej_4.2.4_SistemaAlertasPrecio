public class NotificadorEmail implements ObservadorPrecio{
    private String correoUsuario;
    public NotificadorEmail(String correoUsuario){
        this.correoUsuario = correoUsuario;
    }
    @Override
    public void actualizar(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja){
        //Cambia el asunto del correo si la rebaja es importante (20% o más)
        String asunto = (porcentajeRebaja >= 20.0) ? "¡GRAN OFERTA!" : "Bajó de precio un favorito";
        System.out.printf("Email a %s [%s]: '%s' bajó un %.1f%% (antes $%.2f, ahora $%.2f)%n", correoUsuario, asunto, nombreProducto, porcentajeRebaja, precioAnterior, precioNuevo);
    }
}