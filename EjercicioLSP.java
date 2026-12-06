// 1. Clase Base: Asumimos que Coche = Motor de Combustión
class Coche {
    public void acelerar() {
        System.out.println("Acelerando...");
    }

    public void llenarGasolina() {
        System.out.println("Llenando el tanque de gasolina...");
    }
}

// 2. Un coche normal (Cumple LSP)
class FordFiesta extends Coche {
    // Hereda todo y funciona bien
}

// 3. El coche que rompe el sistema (Viola LSP)
class Tesla extends Coche {
    @Override
    public void acelerar() {
        System.out.println("Acelerando silenciosamente...");
    }

    @Override
    public void llenarGasolina() {
        // ¡ERROR! Un Tesla no tiene tanque de gasolina.
        // Si alguien trata al Tesla como un "Coche" genérico y llama a este método, el programa explota.
        throw new RuntimeException("¡Error! No puedo poner gasolina a una batería.");
    }
}

// 4. Main para probar el error
public class EjercicioLSP {
    public static void main(String[] args) {
        Coche miFord = new FordFiesta();
        Coche miTesla = new Tesla();

        System.out.println("--- Servicio de Gasolinera ---");
        repostarCoche(miFord);  // Funciona
        
        // Aquí está la violación de Liskov:
        // El método espera un 'Coche' y confía en que puede llenarle gasolina.
        // Al pasarle un sustituto (Tesla), falla.
        repostarCoche(miTesla); // ¡CRASH!
    }

    public static void repostarCoche(Coche coche) {
        coche.llenarGasolina();
    }
}
