
public class Inventario {

    private Objetos[] objetos;
    private int cantidad;

    public Inventario() {
        objetos = new Objetos[5];
        cantidad = 0;
    }

    public void agregarObjeto(Objetos elementos) {
        if (cantidad < objetos.length) {
            objetos[cantidad] = elementos;
            cantidad++;
        }
    }
    public void mostrarInventario() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println("- " + objetos[i].getElementos()  );
        }
    }

}
