package br.com.treinamento.arquitetura_spring.montadora.configuration;

import br.com.treinamento.arquitetura_spring.montadora.Motor;
import br.com.treinamento.arquitetura_spring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import br.com.treinamento.arquitetura_spring.montadora.Motor;

@Configuration
public class MontadoraConfiguration {

    @Bean
    public Motor motor() {
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(4);
        motor.setModelo("XPTO-0");
        motor.setTipo(TipoMotor.ASPIRADO);
        return motor;
    }

}
