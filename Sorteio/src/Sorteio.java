import java.util.Scanner;
import java.util.Random;

public class Sorteio {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Random rd = new Random();
	
	int sortear = rd.nextInt(10)+1;
	
	System.out.println("Digite um número de 1 a  10 que seja inteiro");
	int numero = sc.nextInt();
	int contador = 1;
	while(numero != sortear) {
		System.out.println ("Digite outro número ");
		numero = sc.nextInt();
		contador++;
		
	} 
	System.out.println("Você venceu parabens...!");
	System.out.println("O total de palpites foram = " + "" + contador);
	System.out.println("O número sorteado foi = " +" "+ sortear);
	}
	}
	

