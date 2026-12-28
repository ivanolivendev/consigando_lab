package lab.consigando;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Fica na raiz do pacote para encontrar os componentes de qualquer módulo adicionado como dependência. */
@SpringBootApplication
public class ConsigandoLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsigandoLabApplication.class, args);
    }
}
