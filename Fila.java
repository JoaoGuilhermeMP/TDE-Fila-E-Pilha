public class Fila {
    private Node frente;
    private Node tras;

    public Fila() {
        frente = null;
        tras = null;
    }

    public boolean estaVazia() {
        return frente == null;
    }
    
        
    public boolean existeId(String id) {
        Node aux = frente;
        while (aux != null) {
            if (aux.elemento.id.equals(id)) {
                return true;
            }
            aux = aux.proximo;
        }
        return false;
    }



    public void enfileirar(Elemento e) {
        Node novo = new Node(e);
        if (estaVazia()) {
            frente = novo;
            tras = novo;
        } else {
            tras.proximo = novo;
            tras = novo;
        }
    }

    public Elemento desenfileirar() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }
        Elemento e = frente.elemento;
        frente = frente.proximo;
        if (frente == null) tras = null;
        return e;
    }

    public void exibirFila() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.println("=== Fila de Atendimento ===");
        Node aux = frente;
        while (aux != null) {
            aux.elemento.exibirInfoFila();
            aux = aux.proximo;
        }
    }
}
