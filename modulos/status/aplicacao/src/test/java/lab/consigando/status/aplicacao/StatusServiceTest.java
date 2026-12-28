package lab.consigando.status.aplicacao;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StatusServiceTest {

    @Test
    void usaAMensagemQueVemDaPortaDeSaida() {
        var service = new StatusService(() -> "olá");

        assertThat(service.consultar().mensagem()).isEqualTo("olá");
    }
}
