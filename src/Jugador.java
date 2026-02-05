//Se quiere modelar un videojuego sencillo.
// Cada jugador tiene un nombre y una cantidad de vida.
// Además, cada jugador tiene un inventario donde se guardan los objetos que posee.
// Diseña las clases necesarias y programa un ejemplo donde se cree un jugador,
// se le añadan varios objetos al inventario y se muestre su estado.
// El programa principal no debe acceder directamente a los datos del inventario


public class Jugador {
    private String nombre;
    private int vida;
    private Inventario inventario;

    public Jugador(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
        this.inventario = new Inventario();
    }

    public void recogerObjeto(Objetos objeto) {
        inventario.agregarObjeto(objeto);
    }

    public void mostrarEstado() {
        System.out.println("Jugador: " + nombre);
        System.out.println("Vida: " + vida);
        System.out.println("Inventario: " + inventario.mostrarInventario());
    }
}