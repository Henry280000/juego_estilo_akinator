import java.util.Scanner;

public class GameLogic {
    private Node root;
    private Scanner scanner;

    public GameLogic() {
        scanner = new Scanner(System.in);
        root = FileManager.loadTree();
        if (root == null) {
            root = Arbol.createDefaultTree();
        }
    }

    public void play() {
        System.out.println("Piensa en una película o libro y yo intentaré adivinar.");
        play(root);
    }

    private void play(Node current) {
        if (current == null) {
            System.out.println("No tengo más información sobre esto. ¡Ayúdame a aprender!");
            learn(root);
            return;
        }

        if (askYesNo(current.questionOrAnswer)) {
            if (current.yes == null) {
                learn(current);
            } else if (current.yes.yes == null && current.yes.no == null) {
                System.out.println("¿Es " + current.yes.questionOrAnswer + "?");
                if (askYesNo("¿Acerté?")) {
                    System.out.println("¡Lo sabía!");
                } else {
                    learn(current);
                }
            } else {
                play(current.yes);
            }
        } else {
            if (current.no == null) {
                learn(current);
            } else {
                play(current.no);
            }
        }
    }

    private void learn(Node currentNode) {
        System.out.println("No conozco esta película/libro. ");
        boolean isMovie = askYesNo("¿Es una película(si) o un libro(no)?");
        
        System.out.println("¿A qué género pertenece?");
        String genre = scanner.nextLine().trim().toLowerCase();
        
        System.out.println("¿Cuál es su nombre?");
        String newTitle = scanner.nextLine().trim();

        Node genreNode = isMovie ? root.yes : root.no;
        Node current = genreNode;
        Node parentNode = null;
        boolean genreFound = false;

        while (current != null && !genreFound) {
            if (current.questionOrAnswer.toLowerCase().contains(genre.toLowerCase())) {
                genreFound = true;
            } else {
                parentNode = current;
                current = current.no;
            }
        }

        if (!genreFound) {
            Node newGenreNode = new Node("¿Es del género " + genre + "?");
            newGenreNode.yes = new Node(newTitle);
            
            if (parentNode == null) {
                if (isMovie) {
                    root.yes = newGenreNode;
                } else {
                    root.no = newGenreNode;
                }
            } else {
                parentNode.no = newGenreNode;
            }
        } else {
            if (current.yes == null) {
                current.yes = new Node(newTitle);
            } else {
                System.out.println("Dime una pregunta de sí/no que diferencie " + newTitle + 
                                 " de " + current.yes.questionOrAnswer);
                String newQuestion = scanner.nextLine();
                
                System.out.println("Para " + newTitle + ", ¿la respuesta a la pregunta es sí o no?");
                boolean answerIsYes = askYesNo("¿Sí o no?");
                
                Node oldTitle = current.yes;
                Node newQuestionNode = new Node(newQuestion);
                
                if (answerIsYes) {
                    newQuestionNode.yes = new Node(newTitle);
                    newQuestionNode.no = oldTitle;
                } else {
                    newQuestionNode.yes = oldTitle;
                    newQuestionNode.no = new Node(newTitle);
                }
                
                current.yes = newQuestionNode;
            }
        }

        FileManager.saveTree(root);
        System.out.println("¡Gracias por enseñarme algo nuevo!");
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

    public void saveTree() {
        FileManager.saveTree(root);
    }

    public void displayTree() {
        displayTree(root, "");
    }

    private void displayTree(Node current, String prefix) {
        if (current != null) {
            System.out.println(prefix + "|------ " + current.questionOrAnswer);
            displayTree(current.yes, prefix + "|    ");
            displayTree(current.no, prefix + "|    ");
        }
    }
}