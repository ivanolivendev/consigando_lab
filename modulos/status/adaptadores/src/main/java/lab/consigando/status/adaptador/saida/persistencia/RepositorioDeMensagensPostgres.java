package lab.consigando.status.adaptador.saida.persistencia;

import lab.consigando.status.aplicacao.porta.saida.RepositorioDeMensagens;
import org.springframework.stereotype.Repository;

@Repository
class RepositorioDeMensagensPostgres implements RepositorioDeMensagens {

    private static final int BOAS_VINDAS = 1;

    private final MensagemJpaRepository repository;

    RepositorioDeMensagensPostgres(MensagemJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public String mensagemDeBoasVindas() {
        return repository.findById(BOAS_VINDAS).orElseThrow().getTexto();
    }
}
