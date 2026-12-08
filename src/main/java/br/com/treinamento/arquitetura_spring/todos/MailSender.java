package br.com.treinamento.arquitetura_spring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {

    private String remetente;

    public MailSender() {
    }

    public MailSender(String remetente) {
        this.remetente = remetente;
    }

    public void enviar(String mensagem) {
        System.out.println("Enviado email (remetente: " + remetente + "): " + mensagem);
    }
}