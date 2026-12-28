package lab.consigando.status.aplicacao;

import lab.consigando.status.aplicacao.porta.entrada.ConsultarStatus;
import lab.consigando.status.aplicacao.porta.saida.RepositorioDeMensagens;
import lab.consigando.status.dominio.Status;

/** Caso de uso em Java puro: não conhece Spring, HTTP nem banco de dados. */
public class StatusService implements ConsultarStatus {

    private final RepositorioDeMensagens mensagens;

    public StatusService(RepositorioDeMensagens mensagens) {
        this.mensagens = mensagens;
    }

    @Override
    public Status consultar() {
        return new Status(mensagens.mensagemDeBoasVindas(), Runtime.version().toString());
    }
}
