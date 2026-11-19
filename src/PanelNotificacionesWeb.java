public class PanelNotificacionesWeb implements ObservadorPrecio {
    private String usuario;
    public PanelNotificacionesWeb(String usuario){
        this.usuario = usuario;
    }
    @Override
    public void actualizar(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja){
        //Si la rebaja es alta lo muestra como destacado en el panel web
        String etiqueta = (porcentajeRebaja >= 20.0) ? "[DESTACADO]" : "[AVISO]";
        System.out.printf("Panel Web (%s) %s: '%s' tiene %.1f%% OFF - $%.2f%n", usuario, etiqueta, nombreProducto, porcentajeRebaja, precioNuevo);
    }
}