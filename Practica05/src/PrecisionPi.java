// Sebastián Rivero Hernández
// Número de cuenta: 324108297
// Estima pi con dardos al azar hasta que el error contra Math.Pi es menor
// que la tolerancia, y muestra cuantos dardos necesitó.
public class PrecisionPi{
	public static void main (String[] args) {
		final double TOLERANCIA = 0.01;
		// Empieza en 0 para que el error inicial sea mayor que la tolerancia y el while entre al menos una vez
		double estimacion = 0.0;
		int dardosDentro = 0;
		int dardosLanzados = 0; 
		// Sigue lanzando mientras el error no sea menor que la tolerancia
		while (Math.abs (estimacion - Math.PI) >= TOLERANCIA){
			double x = Math.random();
			double y = Math.random();
			// Si la distancia al origen es <= 1 el dardo cayó dentro del cuarto de círculo
			if (x * x + y * y <= 1){
				dardosDentro += 1;
			}
			dardosLanzados +=1;
			// Se recalcula despues de cada dardo para revisar el error en la siguiente vuelta 
			estimacion = 4*((double)dardosDentro/dardosLanzados);
		} 
		System.out.printf ("Se necesitaron %d dardos%nEsta fue la estimacion final: %.6f%n", dardosLanzados,estimacion);
	}
}