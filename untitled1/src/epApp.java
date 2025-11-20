import java.util.Scanner;
import epFanerozoico.epLobeFinnedFishes;
import epProterozoico.epVertebrado;

public class epApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        epLobeFinnedFishes epPez = null;
        epMutacion epMut = new epMutacion();

        int opcion = -1;

        while (opcion != 8) {

            System.out.println("\n=== MENU SISTEMA FILOGENETICO ===");
            System.out.println("1. Crear animal (Lobe-finned fishes)");
            System.out.println("2. Imprimir jerarquía evolutiva");
            System.out.println("3. Determinar sexo del animal");
            System.out.println("4. Saludar()");
            System.out.println("5. Saludar(nombre)");
            System.out.println("6. Comer()");
            System.out.println("7. Realizar mutación");
            System.out.println("8. Salir");
            System.out.print("Seleccione: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    epPez = new epLobeFinnedFishes(1752290591);
                    System.out.println("Animal creado correctamente con la cédula 1752290591.");
                    break;

                case 2:
                    if (epPez != null)
                        epPez.epImprimirJerarquia();
                    else
                        System.out.println("Primero cree un animal.");
                    break;

                case 3:
                    if (epPez != null) {
                        if (epPez.epEsHombre())
                            System.out.println("El animal es Hombre");
                        else
                            System.out.println("El animal es Mujer");
                    } else
                        System.out.println("Primero cree un animal.");
                    break;

                case 4:
                    if (epPez != null)
                        System.out.println(epPez.epSaludar());
                    else
                        System.out.println("Primero cree un animal.");
                    break;

                case 5:
                    if (epPez != null) {
                        System.out.print("Nombre para el saludo: ");
                        String n = sc.nextLine();
                        System.out.println(epPez.epSaludar(n));
                    } else
                        System.out.println("Primero cree un animal.");
                    break;

                case 6:
                    if (epPez != null)
                        epPez.epComer();
                    else
                        System.out.println("Primero cree un animal.");
                    break;

                case 7:
                    if (epPez != null) {
                        epVertebrado epNuevo = epMut.epMutar(epPez);
                        epPez = (epNuevo instanceof epLobeFinnedFishes)
                                ? (epLobeFinnedFishes) epNuevo
                                : epPez;
                    } else
                        System.out.println("Primero cree un animal.");
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
