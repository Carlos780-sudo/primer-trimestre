import java.util.Scanner;

public class Examen2 {
Scanner sc = new Scanner(System.in);{
			String[][] tablero = new String[8][8];
			for (int fila = 0; fila < tablero.length; fila++) {
				for (int columna = 0; columna < tablero.length; columna++) {
					tablero[fila][columna] = ".";	
		
				}
			}
			final String PEON="P";
			final String CABALLO="C";
			tablero[0][1]= CABALLO;
			tablero[6][1]= PEON;
			int movip= 5; 
					
			double[] mostrarP = {5.1,4.1,3.1,2.1,1.1,0.1};
			
			
			int avancePeon= 0;
			
			System.out.print("   ");
			for(int contador1 = 0; contador1 < 8; contador1 ++) {
				System.out.printf("%3d",contador1);
				
				}
				
			System.out.println();
			
			System.out.println("-----------------------------");
			
			for (int fila = 0; fila < tablero.length; fila++) {
				
				System.out.printf("%d | ",fila);
				for(int columna = 0; columna < 8; columna ++) {
					
					System.out.printf(" %s ", tablero[fila][columna]);
			}
			
				System.out.println();	
			}
			boolean jugando=true;
			while(jugando) {
			System.out.println("¿Cual pieza quieres mover? (Caballo/Peon/Salir)");
			String eleccion= sc.next();
			eleccion=eleccion.toUpperCase();
			
			switch (eleccion) {
			case "CABALLO" :
				
				break;

			case "PEON":
				System.out.println("Movimientos validos para el peon");
				tablero[movip+1][1]= ".";
				System.out.println(avancePeon+ "  " + mostrarP[avancePeon]); 
				int peon= sc.nextInt();
				if (peon == avancePeon) {
					tablero[movip][1]= PEON;
					movip--;
					System.out.print("   ");
					for(int contador1 = 0; contador1 < 8; contador1 ++) {
						System.out.printf("%3d",contador1);
						
						}
						
					System.out.println();
					
					System.out.println("-----------------------------");
					
					for (int fila = 0; fila < tablero.length; fila++) {
						
						System.out.printf("%d | ",fila);
						for(int columna = 0; columna < 8; columna ++) {
							
							System.out.printf(" %s ", tablero[fila][columna]);
					}
					
						System.out.println();	
					}
				}
				avancePeon++;
				break;
				
			case "SALIR":
				System.out.println("Gracias por jugar");
				jugando=false;
			}
			}
}
}
