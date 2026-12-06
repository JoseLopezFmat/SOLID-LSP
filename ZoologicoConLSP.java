// 1. Clase Base (Solo lo que TODAS las aves comparten)
class Ave {
    public void comer() {
        System.out.println("Estoy comiendo.");
    }
}

// 2. Interfaz para la capacidad de volar
// (O podrías crear una clase abstracta 'AveVoladora' si prefieres herencia)
interface Volador {
    void volar();
}

// 3. Pato: Es un Ave Y además Vuela
class Pato extends Ave implements Volador {
    @Override
    public void volar() {
        System.out.println("El pato vuela sobre el lago.");
    }
}

// 4. Avestruz: Es un Ave, pero NO implementa Volador
class Avestruz extends Ave {
    // No tiene el método volar, así que nadie intentará hacerla volar por error.
    public void correr() {
        System.out.println("El avestruz corre rápido.");
    }
}

// 5. El Main Corregido
public class ZoologicoConLSP {
    public static void main(String[] args) {
        Pato miPato = new Pato();
        Avestruz miAvestruz = new Avestruz();

        // El método para volar ahora solo acepta cosas que SEGURO vuelan
        hacerVolar(miPato);

        // hacerVolar(miAvestruz); // ESTO DARÍA ERROR DE COMPILACIÓN (Lo cual es bueno)
                                   // El compilador nos protege de cometer el error.

        miAvestruz.comer();
        miAvestruz.correr();
    }

    // Recibimos la interfaz Volador, no la clase Ave
    public static void hacerVolar(Volador volador) {
        volador.volar();
    }


}