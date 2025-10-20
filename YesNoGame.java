/*import java.io.*;
import java.util.Scanner;

class Node implements Serializable {
    String questionOrAnswer;
    Node yes;
    Node no;

    Node(String data) {
        this.questionOrAnswer = data;
        this.yes = null;
        this.no = null;
    }
}

public class YesNoGame {
    private static final String FILE_NAME = "anime_tre.ser";
    private Node root;
    private Scanner scanner;

    public YesNoGame() {
        scanner = new Scanner(System.in);
        root = loadTree();
        if (root == null) {
            root = new Node("¿Es un anime?");
            
            root.yes = new Node("¿Es del género shonen?");
            root.yes.yes = new Node("Dragon Ball");
            root.yes.no = new Node("¿Es del género seinen?");
            root.yes.no.yes = new Node("Tokyo Ghoul");
            root.yes.no.no = new Node("One Punch Man");
            
            root.no = new Node("¿Es del género fantasía?");
            root.no.yes = new Node("Berserk");
            root.no.no = new Node("¿Es del género comedia?");
            root.no.no.yes = new Node("Yotsuba&!");
            root.no.no.no = new Node("Es One Piece");
        }
    }

    private Node loadTree() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Node) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    private void saveTree() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean askYesNo(String question) {
        String response;
        do {
            System.out.println(question + " (si/no)");
            response = scanner.nextLine().trim().toLowerCase();
            if (!response.equals("si") && !response.equals("no")) {
                System.out.println("Por favor, responde solo con 'si' o 'no'.");
            }
        } while (!response.equals("si") && !response.equals("no"));
        return response.equals("si");
    }

    private void learn(Node parent) {
        System.out.println("No conozco este anime/manga. ");
        boolean isAnime = askYesNo("¿Es un anime(si) o un manga(no)?");
        System.out.println("¿A qué género pertenece?");
        String genre = scanner.nextLine().trim();
    
        System.out.println("¿Cuál es su nombre?");
        String newTitle = scanner.nextLine().trim();
    
        // Seleccionar el nodo correcto (anime o manga)
        Node genreNode = isAnime ? root.yes : root.no;
    
        // Buscar si el género ya existe en el árbol
        while (genreNode.no != null && !genreNode.questionOrAnswer.equals("¿Es del género " + genre + "?")) {
            genreNode = genreNode.no;
        }
    
        if (!genreNode.questionOrAnswer.equals("¿Es del género " + genre + "?")) {
            // Si el género no existe, lo creamos
            Node newGenreNode = new Node("¿Es del género " + genre + "?");
            newGenreNode.yes = new Node(newTitle);
            newGenreNode.no = null;
    
            if (genreNode.no == null) {
                genreNode.no = newGenreNode;
            } else {
                newGenreNode.no = genreNode.no;
                genreNode.no = newGenreNode;
            }
        } else {
            // Si el género ya existe, verificar si hay títulos en él
            if (genreNode.yes == null) {
                genreNode.yes = new Node(newTitle);
            } else {
                Node lastTitleNode = genreNode.yes;
        
                // Buscar el último título guardado en este género
                while (lastTitleNode.no != null) {
                    lastTitleNode = lastTitleNode.no;
                }

                System.out.println("Dime una pregunta de sí/no que diferencie " + newTitle + " de " + lastTitleNode.questionOrAnswer);
                String newQuestion = scanner.nextLine();
    
                System.out.println("Para " + newTitle + ", ¿la respuesta a la pregunta es sí o no?");
                boolean answerIsYes = askYesNo("¿Sí o no?");
    
                Node newQuestionNode = new Node(newQuestion);
                if (answerIsYes) {
                    newQuestionNode.yes = new Node(newTitle);
                    newQuestionNode.no = lastTitleNode;
                } else {
                    newQuestionNode.no = new Node(newTitle);
                    newQuestionNode.yes = lastTitleNode;
                }
    
              // Reemplazar el último título con la nueva pregunta
                if (genreNode.yes == lastTitleNode) {
                    genreNode.yes = newQuestionNode;
                } else {
                    Node current = genreNode.yes;
                    while (current.no != lastTitleNode) {
                        current = current.no;
                    }
                    current.no = newQuestionNode;
                }
            }
        }
    
        saveTree();
        System.out.println("No pude adivinarlo esta vez. ¡Gracias por enseñarme!");
    }
    
    
    private void displayTree(Node current, String prefix) {
        if (current != null) {
            System.out.println(prefix + "|------ " + current.questionOrAnswer);
            displayTree(current.yes, prefix + "|	");
            displayTree(current.no, prefix + "|	");
        }
    }

    private void menu() {
        while (true) {
            System.out.println("\nMenú:");
            System.out.println("x - Salir");
            System.out.println("s - Guardar árbol");
            System.out.println("l - Cargar árbol");
            System.out.println("d - Mostrar árbol");
            System.out.println("p - Jugar");
            System.out.print("Seleccione una opción: ");
            
            String choice = scanner.nextLine().trim().toLowerCase();
            switch (choice) {
                case "x":
                    System.out.println("Saliendo del programa...");
                    return;
                case "s":
                    saveTree();
                    System.out.println("Árbol guardado correctamente.");
                    break;
                case "l":
                    root = loadTree();
                    System.out.println("Árbol cargado correctamente.");
                    break;
                case "d":
                    System.out.println("\nEstructura del Árbol de Decisión:");
                    displayTree(root, "");
                    break;
                case "p":
                    startGame();
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        }
    }




    private void play(Node current) {
        if (current == null) {
            System.out.println("No tengo más información sobre esto. ¡Ayúdame a aprender!");
            learn(root); // Se aprende directamente desde la raíz
            return;
        }
    
        if (current.yes == null && current.no == null) {
            System.out.println("¿Es " + current.questionOrAnswer + "?");
            if (askYesNo("¿Acerté?")) {
                System.out.println("¡Nice te gane !");
            } else {
                learn(current);
            }
        } else {
            if (askYesNo(current.questionOrAnswer)) {
                play(current.yes != null ? current.yes : learnAndReturn(current)); // Si `yes` es null, aprende
            } else {
                play(current.no != null ? current.no : learnAndReturn(current)); // Si `no` es null, aprende
            }
        }
    }
    
    // Método auxiliar para aprender y retornar el nodo aprendido
    private Node learnAndReturn(Node parent) {
        learn(parent);
        return parent; // Devuelve el nodo después de aprender
    }
    
    
    

    public void startGame() {
        System.out.println("Piensa en un anime o manga y yo intentaré adivinar.");
        play(root);
    }

    public static void main(String[] args) {
        YesNoGame game = new YesNoGame();
        game.menu();
    }
}
*/
