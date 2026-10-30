//Sebastián Rivero Hernández
//Numero de cuenta: 324108297 
//Este programa estima el valor de pi lanzando dardos al azar en un cuadrado de lado 1
//y contando cuántos caen dentro del cuarto del círculo de radio 1 
import java.util.Scanner; 
public class PiInteractivo{	
	public static void main(String[] args) {
		int totalLanzar = -1;
		int dardosDentro = 0;
		int dardosLanzados = 0;
		Scanner sc = new Scanner(System.in);
		while (totalLanzar <= 0){
			System.out.println("¿Cuántos dardos quieres lanzar?");
			if (sc.hasNextInt()){
				totalLanzar = sc.nextInt();
				if (totalLanzar <= 0){
					System.out.println("El entero debe de ser positivo");
				}
			}else {
				sc.next();
				System.out.println("Lo que escribiste necesita ser un entero, sin decimales y no demasiado grande");
			}	
		} 			
		//Cada vuelta lanza un dardo: x y y son su posicion al azar entre 0 y 1
		while (dardosLanzados < totalLanzar){
			double x = Math.random();
			double y = Math.random();
			//Si la distancia al origen es <= 1 el dardo cayo dentro del cuarto de círculo
			if (x * x + y * y <= 1){
				dardosDentro += 1;
			}
			dardosLanzados +=1;
		}
		// dentro/lanzados se parece a pi/4 que es el area del cuarto de circulo entre area del cuadrado por eso se multiplica por 4
		double pi = 4 * ((double)dardosDentro/ totalLanzar);
		System.out.printf ("Pi : %.6f%nDardos lanzados : %d%nDardos dentro : %d%n", pi, dardosLanzados, dardosDentro);
	}	
}