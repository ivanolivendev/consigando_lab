package lab.consigando.status.aplicacao.porta.entrada;

import lab.consigando.status.dominio.Status;

/** Porta de entrada: o que o módulo oferece para quem está de fora. */
public interface ConsultarStatus {

    Status consultar();
}
