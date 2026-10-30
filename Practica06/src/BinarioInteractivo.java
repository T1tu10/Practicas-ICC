// Sebastián Rivero Hernández
// Número de cuenta 324108297
// Binario Interactivo: pide un numero a convertir a binario valida que sea valido
// pregunta si quieres convertir otro 
import java.util.Scanner;
public class BinarioInteractivo{
	public static void main (String[] args){
		Scanner sc = new Scanner(System.in);
		char decision = 's';
		while (decision == 's' || decision =='S') {
			
		
		int numDividir = -1;
		int residuo = 0;
		String binario = "";
		while (numDividir <= -1){
			System.out.println("¿Qué numero quieres convertir a binario?");
			if (sc.hasNextInt()){
				numDividir = sc.nextInt();
				if (numDividir <= -1){
					System.out.println("El entero no puede ser negativo");
				}
			}else {
				sc.next();
				System.out.println("Lo que escribiste necesita ser un entero, sin decimales y no demasiado grande");
			}	

		}
		int numUsuario = numDividir;
		if (numDividir == 0){
			binario = "0";
		}
		while (numDividir != 0){
			residuo = numDividir % 2;
			numDividir = numDividir / 2;
			binario = residuo + binario;

		} 			 
			System.out.println("El numero " + numUsuario + " en binario es :"+ binario);
			System.out.println("¿Quieres convertir otro número? (s/n)");
			decision = sc.next().charAt(0);
		}
		System.out.println("Fue un gusto atenderte");
	}
}