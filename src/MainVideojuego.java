public class MainVideojuego {
    public static void main(String[] args) {

        Jugador jugador1 = new Jugador("Damián", 100);


        Objetos espada = new Objetos("Espada");
        Objetos escudo = new Objetos("Escudo");
        Objetos pocion = new Objetos("Poción de salud");


        jugador1.recogerObjeto(espada);
        jugador1.recogerObjeto(escudo);
        jugador1.recogerObjeto(pocion);


        jugador1.mostrarEstado();

        Inventario inventario = new Inventario();
    }
}