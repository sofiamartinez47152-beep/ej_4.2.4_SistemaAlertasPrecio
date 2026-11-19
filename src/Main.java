public class Main {
    public static void main(String[] args) {
        ProductoCatalogo teclado = new ProductoCatalogo("Teclado Mecánico", 50000.0);
        //Creo los canales de notificación del cliente
        ObservadorPrecio email = new NotificadorEmail("sofia@mail.com");
        ObservadorPrecio panelWeb = new PanelNotificacionesWeb("sofia_dev");
        //Suscribo ambos canales al producto de la lista de deseos
        teclado.suscribir(email);
        teclado.suscribir(panelWeb);
        //El precio sube, entonces no debe notificar a nadie
        teclado.actualizarPrecio(55000.0);
        //Rebaja chica aprox 9%, entonces notifica como aviso normal
        teclado.actualizarPrecio(50000.0);
        //Rebaja grande: 30%, entonces notifica como oferta destacada
        teclado.actualizarPrecio(35000.0);
    }
}