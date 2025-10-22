public class Elemento {
    String id;
    String descricao;
    String dataHora;
    String nome;
    String motivo;

    public Elemento(String id) {
        this.id = id;
    }

    public void definirSolicitacao(String descricao, String dataHora) {
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    public void definirCliente(String nome, String motivo) {
        this.nome = nome;
        this.motivo = motivo;
    }

    public void exibirInfoPilha() {
        System.out.println("[" + id + "] " + descricao + " | " + dataHora);
    }

    public void exibirInfoFila() {
        System.out.println("[" + id + "] " + nome + " - " + motivo);
    }
}
