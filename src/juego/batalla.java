package juego;
import java.util.Scanner;
public class batalla {
	static Scanner teclado= new Scanner(System.in);
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
	
		
	
		
		String[][] tablero = {
			
				{ "A","A","A","A","A"},
				{ "A","A","A","A","A"},
				{ "A","A","A","A","A"},
				{ "A","A","A","A","A"},
				{ "A","A","A","A","A"}};
		
		String[][] tableroMostrar = {
				
				{ "A","D","D","D","A"},
				{ "S","S","A","S","S"},
				{ "A","A","A","A","A"},
				{ "F","F","A","A","A"},
				{ "A","A","A","F","F"}};
		
		
		int filas= 5;
		int col = 5;
		
		for(int i = 0; i < tablero.length; i++) {
			System.out.print("|");
			for (int j = 0; j <tablero[i].length ; j++){
				System.out.print(tablero [i][j]+"|");
			}
			 System.out.println();
		}
	     
			 filas = validar("ingresar cordenada de fila (1-5)");
			 col = validar("ingrsa cordenda de columna (1-5)");
			 
			 
			 
		
		
	}
		
		public static int validar(String mensaje) {
			
			int cordenada = 0;
			boolean valido = false;
			
			while (!valido) {

				System.out.print(mensaje);
				
				if (teclado.hasNext()) {
					cordenada= teclado.nextInt();
					
					if(cordenada >=1 && cordenada <=5) {
						valido = true;
						}else{
							System.out.print("dato no valido tiene que estara en el rango de 1-5 vulve a intentar");
						}
							
						
					}else{
						System.out.print("error tienes que ingresra un numero entero");
						  teclado.next();
					}
					
					}
				
				  return cordenada;
			}
				
			}
			
			
			
		
		
					  
	


