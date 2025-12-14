import java.util.Scanner;
public class Examen1 {
 public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
		 final int SaldoInicial= 100;
		 int saldo=100;
		 int[] retiros = new int[5];
		 int[] ingresos = new int[5];
		 int i=0;
		 int r=0;
		 while (true) {
		System.out.println("----CAJERO AUTOMATICO------");
		System.out.println("que desea hacer hoy");
		System.out.println("1. Consultar dato");
		System.out.println("2. Ingresar dinero");
		System.out.println("3. Retirar dinero");
		System.out.println("4. Ver histrial");
		System.out.println("5. Salir");
		System.out.println();
		
		int opcion = sc.nextInt();
		
		switch (opcion) {
		case 1: 
			System.out.print("su saldo es: $" + SaldoInicial);
			break;
			
		case 2: 
			System.out.print("cuanto desea ingresar: ");
			int ingreso = sc.nextInt();
			
			ingresos[i]= ingreso;
			
			saldo = saldo + ingreso;
			System.out.println("Ingreso realizad");
			System.out.printf("Su nuevo saldo es: $"+ saldo);
			i++;
			break;
			
		case 3:
			System.out.print("cuanto quiere retirar: ");
			int retiro= sc.nextInt();
			
			retiros[r]= retiro;
				
			while (retiro > saldo) {
				
				System.out.println("No puedes retimar mas de lo que tienes");
				System.out.print("cuanto quiere retirar: ");
				retiro= sc.nextInt();
				
			}
			saldo = saldo-retiro;
			System.out.println("Retirada realizada");
			System.out.printf("Su nuevo saldo es: $"+saldo);
			
			r++;
			break;
			
		case 4: 
			System.out.print("historial de retiros: ");
			for(int historial: retiros) {
				System.out.print(" $"+historial+" ");
				
			}
			System.out.println();
			System.out.print("historial de ingresos");
			for(int historial: ingresos) {
				System.out.print(" $"+historial+" ");
				
			}
			break;
				
			
			
		case 5: break; 
		}
		
		System.out.println();
		 }
 }
}

