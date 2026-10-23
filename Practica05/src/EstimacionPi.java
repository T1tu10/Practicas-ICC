//Sebastián Rivero Hernández
//Numero de cuenta: 324108297 
//Este programa estima el valor de pi lanzando dardos al azar en un cuadrado de lado 1
//y contando cuántos caen dentro del cuarto del círculo de radio 1 
public class EstimacionPi{	
	public static void main(String[] args) {
		final int TOTAL_LANZAR = 1000000;
		int dardosDentro = 0;
		int dardosLanzados = 0;
		//Cada vuelta lanza un dardo: x y y son su posicion al azar entre 0 y 1
		while (dardosLanzados < TOTAL_LANZAR){
			double x = Math.random();
			double y = Math.random();
			//Si la distancia al origen es <= 1 el dardo cayo dentro del cuarto de círculo
			if (x * x + y * y <= 1){
				dardosDentro += 1;
			}
			dardosLanzados +=1;
		}
		// dentro/lanzados se parece a pi/4 que es el area del cuarto de circulo entre area del cuadrado por eso se multiplica por 4
		double pi = 4 * ((double)dardosDentro/ TOTAL_LANZAR);
		System.out.printf ("Pi : %.6f%nDardos lanzados : %d%nDardos dentro : %d%n", pi, dardosLanzados, dardosDentro);
	}	
}