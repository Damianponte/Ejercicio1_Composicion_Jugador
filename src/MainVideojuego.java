public class MainVideojuego {
    public static void main(String[] args) {
        Jugador player=new Jugador("Damian",100);

        player.agregarObjetoAlInventario((new Objetos("espada",3)));
        player.agregarObjetoAlInventario((new Objetos("pocionMagica",4)));
        player.mostrarEstado();

    }
}
