import java.util.Locale;
import java.util.Scanner;

public class exercicioSeis {

	public static void main(String[] args) {
		double a, b, c, areaCirculo, areaTrapezio, areaQuadrado, areaRetangulo, areaTriangulo;
		double pi = 3.14159;
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		a = sc.nextDouble();
		b = sc.nextDouble();
		c = sc.nextDouble();
		//Triangulo
		areaTriangulo = (a * c) / 2;
		//circulo
		areaCirculo = pi*Math.pow(c,2);
		//Trapezio
        areaTrapezio = ((a+b)*c) / 2;
        //Quadrado
        areaQuadrado = b * b;
        //Retangulo
        areaRetangulo = a * b;
       
        System.out.printf("Triangulo = %.3f%n",areaTriangulo);
		System.out.printf("Circulo = %.3f%n",areaCirculo);
		System.out.printf("Trapezio = %.3f%n",areaTrapezio);
		System.out.printf("Quadrado = %.3f%n",areaQuadrado);
		System.out.printf("Retangulo =  %.3f%n",areaRetangulo);
		
		sc.close();

	}

}
