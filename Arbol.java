public class Arbol {
    public static Node createDefaultTree() {
        Node root = new Node("¿Es una pelicula?");
        
        root.yes = new Node("¿Es del genero de accion?");
        root.yes.yes = new Node("Fast and Furious");
        root.yes.no = new Node("¿Es del genero comedia?");
        root.yes.no.yes = new Node("Son como niños");
        root.yes.no.no = new Node("El conjuro");
        
        root.no = new Node("¿Es del genero fantasia?");
        root.no.yes = new Node("El señor de los anillos");
        root.no.no = new Node("¿Es del genero de negocios?");
        root.no.no.yes = new Node("Piensa y hagase rico");
        root.no.no.no = new Node("Asesinos sin rostro");
        
        return root;
    }
}