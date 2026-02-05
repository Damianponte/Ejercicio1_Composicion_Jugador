public class Inventario {
    private Objetos[] objetos;
    private int contador; // lleva la cantidad de objetos actuales
    private final int CAPACIDAD = 10; // tamaño máximo del inventario

    public Inventario() {
        objetos = new Objetos[CAPACIDAD];
        contador = 0;
    }

    public void agregarObjeto(Objetos objeto) {
        if (contador < CAPACIDAD) {
            objetos[contador] = objeto;
            contador++;
        } else {
            System.out.println("Inventario lleno. No se puede agregar: " + objeto.getNombre());
        }
    }
    public String mostrarInventario() {
        if (contador == 0) {
            return "Inventario vacío";
        }

        String resultado = "";

        for (int i = 0; i < contador; i++) {
            resultado = resultado + objetos[i].getNombre();
            if (i < contador - 1) {
                resultado =resultado + ", ";
            }
        }

        return resultado;
    }
}