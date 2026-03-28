import java.util.Scanner;
public class Detodo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Solamente estoy haciendo una prueba de git");
		System.out.println("cual es tu nombre?");
		String nombre = sc.nextLine();
		System.out.println("Hola " + nombre + "!");
		System.out.println("Tambien necesito tus apellidos");
		String apellido = sc.nextLine();
		System.out.println("tu nombre completo es :" + nombre + apellido);
		
		int edad;
		int años;
		
		
		System.out.println("ingresa tu edad actual");
		edad = sc.nextInt();
		años = 2026 - edad;
		System.out.println("Tu naciste en el año " + años);
		
		System.out.println("Felicidades vas por buen camino");
		
	}

}
