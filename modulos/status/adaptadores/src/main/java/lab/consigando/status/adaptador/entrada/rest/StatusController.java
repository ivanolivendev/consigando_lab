package lab.consigando.status.adaptador.entrada.rest;

import lab.consigando.status.aplicacao.porta.entrada.ConsultarStatus;
import lab.consigando.status.dominio.Status;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class StatusController {

    private final ConsultarStatus consultarStatus;

    StatusController(ConsultarStatus consultarStatus) {
        this.consultarStatus = consultarStatus;
    }

    @GetMapping("/api/v1/status")
    Status consultar() {
        return consultarStatus.consultar();
    }
}
