

public class Jugador {
    //Ejercicio 1
    //Se quiere modelar un videojuego sencillo. Cada jugador tiene un nombre y una cantidad de vida.
    // Además, cada jugador tiene un inventario donde se guardan los objetos que posee.
    // Diseña las clases necesarias y programa un ejemplo donde se cree un jugador,
    // se le añadan varios objetos al inventario y se muestre su estado.
    // El programa principal no debe acceder directamente a los datos del inventario.

        private String nombreJugador;
        private int vida;
        private Inventario inventario;


    public Jugador(String nombreJugador, int vida) {
        this.nombreJugador = nombreJugador;
        this.vida = vida;
        this.inventario = new Inventario();
    }
    public void agregarObjetoAlInventario(Objetos objeto) {
        inventario.agregarObjeto(objeto);
    }
    public void mostrarEstado() {
        System.out.println("Jugador: " + nombreJugador);
        System.out.println("Vida: " + vida);
        inventario.mostrarInventario();
    }
}
