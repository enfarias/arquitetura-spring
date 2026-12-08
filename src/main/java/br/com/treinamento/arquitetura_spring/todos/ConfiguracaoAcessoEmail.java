package br.com.treinamento.arquitetura_spring.todos;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoAcessoEmail {

    private final AppProperties properties;

    public ConfiguracaoAcessoEmail(AppProperties properties) {
        this.properties = properties;
    }

    @Bean
    public MailSender mailSender() {
        String remetente = properties.getVariavel();
        return new MailSender(remetente);
    }
}