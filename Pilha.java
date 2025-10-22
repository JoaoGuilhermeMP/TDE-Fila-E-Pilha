public class Pilha {
    private Node topo;

    public Pilha() {
        topo = null;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public boolean existeId(String id) {
        Node aux = topo;
        while (aux != null) {
            if (aux.elemento.id.equals(id)) {
                return true;
            }
            aux = aux.proximo;
        }
        return false;
    }

    public void empilhar(Elemento e) {
        Node novo = new Node(e);
        novo.proximo = topo;
        topo = novo;
    }

    public Elemento desempilhar() {
        if (estaVazia()) {
            System.out.println("Histórico vazio!");
            return null;
        }
        Elemento e = topo.elemento;
        topo = topo.proximo;
        return e;
    }

    public void exibirPilha() {
        if (estaVazia()) {
            System.out.println("Histórico vazio!");
            return;
        }
        System.out.println("=== Histórico de Solicitações ===");
        Node aux = topo;
        while (aux != null) {
            aux.elemento.exibirInfoPilha();
            aux = aux.proximo;
        }
    }
}
