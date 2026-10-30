// Sebastián Rivero Hernández
// Número de cuenta 324108297
// Cotiza un prestamo de Pines: valida los datos, ajusta la tasa segun el tipo
// de cliente y calcula el interes simple y compuesto 
import java.util.Scanner;
public class CabanaDelMisterio{
	public static void main (String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Escribe el nombre del usuario");
		String cliente1 = sc.nextLine();
		double capital = -1;
		double tasaAnual = -1;
		int plazoMeses = -1;
		double tasaAplicada = 0;
		int decisionCliente = -1;
		while (capital <= 0){
			System.out.println("¿Cuál es el capital del cliente?");
			if (sc.hasNextDouble()){
				capital = sc.nextDouble();
				if (capital <= 0){
					System.out.println("El capital no puede ser 0 o menor");
				}
			}else {
				sc.next();
				System.out.println("Lo que escribiste necesita ser un numero positivo y no demasiado grande");
			}
		}	

		double deuda = capital;
		// P Y R son para futuros clientes con la clasifcación de cada uno
		char clientePreferente = 'P';
		char clienteRiesgoso = 'R';
		char clienteEstandar = 'E';
		// Registra la clasificación de Robbie 
		char clasificacionCliente = 'X';
		while (clasificacionCliente != 'P' && clasificacionCliente !='R' && clasificacionCliente != 'E'){
			System.out.println("¿Cuál es la clasificación del cliente");
			clasificacionCliente = sc.next().charAt(0);
			if (clasificacionCliente != 'P' && clasificacionCliente !='R' && clasificacionCliente != 'E'){
				System.out.println("Solo se acepta P, E o R como clasificación");
			}
		}
		while (tasaAnual < 0){
			System.out.println("¿Cuál es la tasa anual?");
			if (sc.hasNextDouble()){
				tasaAnual = sc.nextDouble();
				if (tasaAnual < 0){
					System.out.println("La tasa anual no debe ser negativa");
				}
			}else {
				sc.next();
				System.out.println("Lo que escribiste necesita ser un numero positivo y no demasiado grande");
			}
		}	

		while (plazoMeses <= 0){
			System.out.println("¿En cuantos meses se pagara?");
			if (sc.hasNextInt()){
				plazoMeses = sc.nextInt();
				if (plazoMeses <= 0){
					System.out.println("El plazo en meses debe ser mayor a 0");
				}
			}else {
				sc.next();
				System.out.println("Lo que escribiste necesita ser un entero positivo y no demasiado grande");
			}
		}	
			// Se calcula en cuantos años terminara de pagar
			double tiempoEnAnios = plazoMeses / 12.0;
			// Ajusta la tasa según el tipo de cliente: P -2, R +3, E se queda igual
			if (clasificacionCliente == 'P'){
				tasaAplicada = tasaAnual -2;
			}else if (clasificacionCliente == 'R'){
				tasaAplicada = tasaAnual + 3;
			} else{
				tasaAplicada = tasaAnual;
			}
			// Pasa la tasa anual en porcentaje a tasa mensual en decimal 
			double tasaMensual = tasaAplicada/100/12;
		int operaciones = 0; 
		int errores = 0;	
		while (decisionCliente != 0 && operaciones < 5	&& errores < 3){
			System.out.println("#### Sistema de prestamos de la cabaña del misterio ####");
			System.out.println("Las operaciones disponibles son:");
			System.out.println("1) Cotizar con interes simple");
			System.out.println("2) Cotizar con interes compuesto");
			System.out.println("3) Comparar interes simple y compuesto");
			System.out.println("4) Cambiar del capital del prestamo");
			System.out.println("0) Salir");
			System.out.println("Por favor, eliga una opción");
			if (sc.hasNextInt()){
				decisionCliente = sc.nextInt();
				if (decisionCliente == 1){
					// Es cuanto va a pagar de interes simple
					double interes = capital * (tasaAplicada / 100) * tiempoEnAnios;
					// Precio final a pagar
					double total = capital + interes;
					// Cuanto se pagara mes a mes 	
					double mensualidad = total / plazoMeses;
					System.out.printf("El cliente : %s tiene una clasificación : %c (P = preferente, E = estandar, R = riesgoso)%n", cliente1, clasificacionCliente);	
					System.out.printf("El precio del producto es de : $%.2f y la Tasa Anual que pagará es de : %.0f%% %n",capital, tasaAplicada);
					System.out.printf("El tiempo estimado que se tardara en pagar es de : %d meses es decir : %.2f en años %n", plazoMeses, tiempoEnAnios);
					System.out.printf("Esto es lo que va a pagar de interes: $%.2f%nEste sera el pago total: $%.2f%nEn esto quedarian las mensualidades: $%.2f %n", interes, total, mensualidad);
					operaciones = operaciones + 1;
					}else if (decisionCliente == 2){
						System.out.printf("El cliente : %s tiene una clasificación : %c (P = preferente, E = estandar, R = riesgoso)%n", cliente1, clasificacionCliente);	
						System.out.printf("El precio del producto es de : $%.2f y la Tasa Anual que pagará es de : %.0f%% %n",capital, tasaAplicada);
						System.out.printf("El tiempo estimado que se tardara en pagar es de : %d meses es decir : %.2f en años %n", plazoMeses, tiempoEnAnios);
						deuda = capital;
						// Cada mes la deuda crece sobre el saldo del mes anterior (interés compuesto)
						for (int mes = 1; mes <= plazoMeses; mes++){
						deuda = deuda * (1 + tasaMensual);
						System.out.printf("En el mes %d se tiene un saldo de %.2f%n", mes,deuda);
						}
						// El interés compuesto es lo que creció la deuda 
						double interesCompuesto = deuda - capital;
						// El mismo saldo final con la fórmula para comparar con el for 
						double saldoMathPow = capital * Math.pow(1 + tasaMensual, plazoMeses);
						System.out.printf("Esto es el interes compuesto $%.2f y el total compuesto $%.2f%n", interesCompuesto, deuda);
						System.out.printf("Este resultado del total compuesto se calculo con Math.Pow $%.2f%n" ,saldoMathPow);
						operaciones = operaciones + 1;					
					} else if (decisionCliente == 3){
						double interesCompuesto = capital * Math.pow(1 + tasaMensual, plazoMeses) - capital;
						double interesSimple = capital * (tasaAplicada / 100) * tiempoEnAnios;
						System.out.printf("Este es el interes simple : $%.2f y este el interes compuesto: $%.2f%n",interesSimple, interesCompuesto);
						if (interesCompuesto > interesSimple){
							double diferencia = interesCompuesto - interesSimple;
							System.out.printf("El interes compuesto es mayor por: $%.2f%n", diferencia);
						}else {
							double diferencia = interesSimple - interesCompuesto;
							System.out.printf("El interes simple es mayor por: $%.2f%n", diferencia);
						}
						operaciones = operaciones + 1;
						}else if (decisionCliente == 4){
							capital = -1;
							while (capital <= 0){
							System.out.println("¿Cuál es el capital del cliente?");
							if (sc.hasNextDouble()){
							capital = sc.nextDouble();
							if (capital <= 0){
							System.out.println("El capital no puede ser 0 o menor");
							}
							}else {
							sc.next();
							System.out.println("Lo que escribiste necesita ser un numero positivo y no demasiado grande");
							}
						}
							System.out.printf("El nuevo capital es: $%.2f%n",capital);
							operaciones = operaciones + 1;	
							}else if (decisionCliente == 0){
								System.out.println("Saliendo del sistema");
							}else{
								System.out.println("Esa no es una opcion valida");
			errores = errores + 1;
			}
		}else {
				sc.next();
				System.out.println("Lo que escribiste necesita ser un numero positivo y no demasiado grande");
			errores = errores + 1;
			}
		}		
		String motivo = "";
		if ( operaciones == 5 ){
			motivo = "Se alcanzo el limite de 5 operaciones";
		}else if (errores == 3){
			motivo = "Se alcanzo el limite de 3 errores";
		}else {
			motivo = "El cliente eligio salir";
		}
		System.out.println("El motivo del cierre fue:" + motivo);
		System.out.printf("El nombre del cliente: %s%nLas operaciones realizadas: %d%nLos errores: %d%nEl capital final: %.2f%nEl motivo: %s%n ", cliente1,operaciones,errores,capital,motivo);
		System.out.println("Fue un gusto atenderte");
	}	
}


