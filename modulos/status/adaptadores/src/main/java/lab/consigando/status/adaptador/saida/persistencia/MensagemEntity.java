package lab.consigando.status.adaptador.saida.persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(schema = "status", name = "mensagem")
class MensagemEntity {

    @Id
    private Integer id;

    private String texto;

    protected MensagemEntity() {
    }

    String getTexto() {
        return texto;
    }
}
