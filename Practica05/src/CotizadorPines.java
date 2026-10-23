// Sebastián Rivero Hernández
// Número de cuenta 324108297
// Cotiza un prestamo de Pines: valida los datos, ajusta la tasa segun el tipo
// de cliente y calcula el interes simple y compuesto 
public class CotizadorPines{
	public static void main (String[] args){

	  	String cliente1 = "Robbie Valentino";
		int capital = 12899;
		double tasaAnual = 15;
		double plazoMeses = 21;
		double tasaAplicada = 0;
		double deuda = capital;
		// P Y R son para futuros clientes con la clasifcación de cada uno
		char clientePreferente = 'P';
		char clienteRiesgoso = 'R';
		char clienteEstandar = 'E';
		// Registra la clasificación de Robbie 
		char clasificacionCliente = clienteEstandar;
		// Revisa los datos antes de calcular: si alguno no es valido, muestra el error y no calcula nada
		if (capital<= 0){
			System.out.println("Tu capital tiene que ser mayor a 0");
		}else if (tasaAnual <= 0){
			System.out.println("La tasa anual debe ser mayor a 0");
		}else if (plazoMeses <= 0) {
			System.out.println("Los plazos en meses deben ser mayor a 0");
		}else if (clasificacionCliente != 'P' && clasificacionCliente !='R' && clasificacionCliente != 'E'){
			System.out.println ("Tu clasificación es incorrecta");
		}else {
			// Se calcula en cuantos años terminara de pagar
			double tiempoEnAnios = plazoMeses / 12;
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
			// Cada mes la deuda crece sobre el saldo del mes anterior (interés compuesto)
			for (int mes = 1; mes <= plazoMeses; mes++){
				deuda = deuda * (1 + tasaMensual);
				System.out.printf("En el mes %d se tiene un saldo de %.2f%n", mes,deuda);
			}
			// El interés compuesto es lo que creció la deuda 
			double interesCompuesto = deuda - capital;
			// El mismo saldo final con la fórmula para comparar con el for 
			double saldoMathPow = capital * Math.pow(1 + tasaMensual, plazoMeses);
			// Es cuanto va a pagar de interes simple
			double interes = capital * (tasaAplicada / 100) * tiempoEnAnios;
			// Precio final a pagar
			double total = capital + interes;
			// Cuanto se pagara mes a mes 	
			double mensualidad = total / plazoMeses;
			System.out.printf("El cliente : %s tiene una clasificación : %c (P = preferente, E = estandar, R = riesgoso)%n", cliente1, clasificacionCliente);	
			System.out.printf("El precio del producto es de : $%d y la Tasa Anual que pagará es de : %.0f%% %n",capital, tasaAplicada);
			System.out.printf("El tiempo estimado que se tardara en pagar es de : %.0f meses es decir : %.2f en años %n", plazoMeses, tiempoEnAnios);
			System.out.printf("Esto es lo que va a pagar de interes: $%.2f%nEste sera el pago total: $%.2f%nEn esto quedarian las mensualidades: $%.2f %n", interes, total, mensualidad);
			System.out.printf("Esto es el interes compuesto $%.2f y el total compuesto $%.2f%n", interesCompuesto, deuda);
			System.out.printf("Este resultado del total compuesto se calculo con Math.Pow $%.2f%n" ,saldoMathPow);
		}
	}
}
