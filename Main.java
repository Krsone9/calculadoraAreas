import figurasGeometricasPlanas.FigurasGeometricasPlanas;

import  java.util.Scanner;
import controladorEntrada.ModificadorEntradaDatos;

class EntradaDatos{
    Scanner sc = new Scanner(System.in);
    ModificadorEntradaDatos entradaProcesada = new ModificadorEntradaDatos();

    public String elegirFigura() {
        System.out.println("Introduzca la figura cuya área quiera calcular: ");
        String entrada = entradaProcesada.entradaTextoProcesada(sc.nextLine());
        return entrada;
    }

    public double introducirBase() {
        System.out.println("Introduzca la base: ");
        double base = ModificadorEntradaDatos.entradaNumericaProcesada(sc.nextLine());
        return base;
    }
    public double introducirAltura() {
        System.out.println("Introduzca la altura: ");
        double altura = ModificadorEntradaDatos.entradaNumericaProcesada(sc.nextLine());
        return altura;
    }
    public double introducirLado(){
        System.out.println("Introduzca el lado: ");
        double lado = ModificadorEntradaDatos.entradaNumericaProcesada(sc.nextLine());
        return lado;
        }
    public int introducirNumeroLados(){
        System.out.println("Introduzca el número de lados: ");
        int numeroLados = (int) ModificadorEntradaDatos.entradaNumericaProcesada(sc.nextLine());
        return numeroLados;
    }
    public double introducirDiagonalMayor(){
        System.out.println("Introduzca la diagonal mayor: ");
        double diagonalMayor = ModificadorEntradaDatos.entradaNumericaProcesada(sc.nextLine());
        return diagonalMayor;
    }
    public double introducirDiagonalMenor(){
        System.out.println("Introduzca la diagonal menor: ");
        double diagonalMenor = ModificadorEntradaDatos.entradaNumericaProcesada(sc.nextLine());
        return diagonalMenor;
    }

}
class ProcesarEntrada {
    EntradaDatos parametrosFigura = new EntradaDatos();

    public double triangulo() {
        double base = parametrosFigura.introducirBase();
        double altura = parametrosFigura.introducirAltura();
        double areaT = FigurasGeometricasPlanas.areaTriangulo(base, altura);
        System.out.println("El área del triángulo es: " + areaT);
        return areaT;

    }

    public double poligonoRegular() {
        int numeroLados = parametrosFigura.introducirNumeroLados();
        double lado = parametrosFigura.introducirLado();
        double areaPoligono = (double) FigurasGeometricasPlanas.areaPoligonoRegular(numeroLados,lado);
        System.out.println("El área del polígono es: " + areaPoligono);
        return areaPoligono;
    }

    public double rectangulo() {
        double base = parametrosFigura.introducirBase();
        double altura = parametrosFigura.introducirAltura();
        double areaRectangulo = FigurasGeometricasPlanas.areaRectangulo(base, altura);
        System.out.println("El área del rectángulo es: " + areaRectangulo);
        return areaRectangulo;
    }

    public double rombo() {
        double diagonalMayor = parametrosFigura.introducirDiagonalMayor();
        double diagonalMenor = parametrosFigura.introducirDiagonalMenor();
        double areaRombo = FigurasGeometricasPlanas.areaRombo(diagonalMayor, diagonalMenor);
        System.out.println("El área del rombo es: " + areaRombo);
        return areaRombo;
    }

    public double cuadrado() {
        double lado = parametrosFigura.introducirLado();
        double areaCuadrado = FigurasGeometricasPlanas.areaCuadrado(lado);
        System.out.println("El área del polígono es: " + areaCuadrado);
        return areaCuadrado;
    }
}

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        EntradaDatos entradaFigura = new EntradaDatos();
        ProcesarEntrada procesador = new ProcesarEntrada();

        System.out.println("Bienvenido");
        System.out.println("Puede elegir entre las siguientes figuras: triángulo, polígono regular, rectángulo, rombo, cuadrado");
        try {
            while (true) {
                String figura = entradaFigura.elegirFigura();
                if (figura.equals("salir")) {
                    System.out.println("Saliendo del programa... ¡ Hasta pronto!");
                    sc.close();
                    break;
                } else if (!figura.isEmpty()) {
                    switch (figura){
                        case "triangulo":
                            procesador.triangulo();
                            break;
                        case "poligono regular":
                            procesador.poligonoRegular();
                            break;
                        case "rectangulo":
                            procesador.rectangulo();
                            break;
                        case "rombo":
                            procesador.rombo();
                            break;
                        case "cuadrado":
                            procesador.cuadrado();
                            break;
                        default:
                            System.out.println("Entrada no válida. Por favor, inténtelo de nuevo");
                            continue;
                    }
                } else {
                    System.out.println("Entrada vacía");
                }
            break;
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    sc.close();
    }
}
