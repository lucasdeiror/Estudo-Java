public class FilaPrioridade {

    public static void main(String[] args) {

        Fila<String> filaNormal = new Fila<>();
        Fila<String> filaEspecial = new Fila<>();

        filaNormal.Inserir("Normal 1");
        filaNormal.Inserir("Normal 2");
        filaNormal.Inserir("Normal 3");
        filaNormal.Inserir("Normal 4");
        filaNormal.Inserir("Normal 5");

        filaEspecial.Inserir("Especial 1");
        filaEspecial.Inserir("Especial 2");
        filaEspecial.Inserir("Especial 3");

        System.out.println("=== ATENDIMENTO DOS 5 CAIXAS ===");

        for (int posicao = 1; posicao <= 5; posicao++) {

            Fila<String> filaPreferencial;

            if (posicao <= 2) {
                filaPreferencial = filaEspecial;
            } else {
                filaPreferencial = filaNormal;
            }

            Fila<String> filaAlternativa;
            if (posicao <= 2) {
                filaAlternativa = filaNormal;
            } else {
                filaAlternativa = filaEspecial;
            }
            String atendido;

            if (!filaPreferencial.isEmpty()) {
                atendido = filaPreferencial.Recuperar();
                filaPreferencial.Remover();
            } else if (!filaAlternativa.isEmpty()) {
                atendido = filaAlternativa.Recuperar();
                filaAlternativa.Remover();
            } else {
                atendido = "Nenhuma pessoa disponível";
            }
            System.out.println("Caixa " + posicao + ": " + atendido);
        }
        System.out.println();
        System.out.println("Fila Normal restante: " + filaNormal.tamanho());
        System.out.println("Fila Especial restante: " + filaEspecial.tamanho());
    }
}
