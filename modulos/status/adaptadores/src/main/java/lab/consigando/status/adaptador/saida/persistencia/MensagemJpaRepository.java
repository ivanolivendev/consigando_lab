package lab.consigando.status.adaptador.saida.persistencia;

import org.springframework.data.jpa.repository.JpaRepository;

interface MensagemJpaRepository extends JpaRepository<MensagemEntity, Integer> {
}
