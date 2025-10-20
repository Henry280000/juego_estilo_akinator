import java.util.Scanner;

public class Menu {
    private GameLogic gameLogic;
    private Scanner scanner;

    public Menu() {
        gameLogic = new GameLogic();
        scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\nMenú:");
            System.out.println("x - Salir");
            System.out.println("s - Guardar árbol");
            System.out.println("l - Cargar árbol");
            System.out.println("d - Mostrar árbol");
            System.out.println("j - Jugar");
            System.out.print("Seleccione una opción: ");
            
            String choice = scanner.nextLine().trim().toLowerCase();
            switch (choice) {
                case "x":
                    System.out.println("Saliendo del programa...");
                    return;
                case "s":
                    gameLogic.saveTree();
                    System.out.println("Árbol guardado correctamente.");
                    break;
                case "l":
                    gameLogic = new GameLogic();
                    System.out.println("Árbol cargado correctamente.");
                    break;
                case "d":
                    System.out.println("\nEstructura del Árbol de Decisión:");
                    gameLogic.displayTree();
                    break;
                case "j":
                    gameLogic.play();
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        }
    }
}
//hshshdhhdhd skdj