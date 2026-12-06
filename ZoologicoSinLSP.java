// 1. La clase Base
class Ave {
    public void volar() {
        System.out.println("Estoy volando alto...");
    }

    public void comer() {
        System.out.println("Estoy comiendo.");
    }
}

// 2. Una subclase que cumple (Pato)
class Pato extends Ave {
    @Override
    public void volar() {
        System.out.println("El pato vuela sobre el lago.");
    }
}

// 3. La subclase que no cumple el principio de  Liskov (Avestruz)
class Avestruz extends Ave {
    @Override
    public void volar() {
        // ¡PROBLEMA! El avestruz no puede volar, así que lanzamos un error.
        // Esto rompe la promesa de la clase padre "Ave".
        throw new RuntimeException("¡ERROR! Las avestruces no vuelan.");
    }
}

// 4. El Main que explota
public class ZoologicoSinLSP {
    public static void main(String[] args) {
        Ave miPato = new Pato();
        Ave miAvestruz = new Avestruz();

        System.out.println("--- Probando Pato ---");
        hacerVolarAve(miPato); // Funciona

        System.out.println("--- Probando Avestruz ---");
        // El método espera un "Ave" y asume que puede volar.
        hacerVolarAve(miAvestruz);
    }

    public static void hacerVolarAve(Ave ave) {
        // Este código confía en que todas las Aves vuelan.
        // Liskov dice: "No debería necesitar saber qué tipo de ave es".
        ave.volar();
    }
}