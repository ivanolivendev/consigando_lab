package lab.consigando.status.adaptador;

import lab.consigando.status.aplicacao.StatusService;
import lab.consigando.status.aplicacao.porta.saida.RepositorioDeMensagens;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Liga o caso de uso, que não conhece o Spring, aos adaptadores. */
@Configuration
class StatusConfiguration {

    @Bean
    StatusService statusService(RepositorioDeMensagens mensagens) {
        return new StatusService(mensagens);
    }
}
