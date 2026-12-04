package br.com.treinamento.arquitetura_spring.montadora.api;

import br.com.treinamento.arquitetura_spring.montadora.Carro;
import br.com.treinamento.arquitetura_spring.montadora.CarroStatus;
import br.com.treinamento.arquitetura_spring.montadora.Chave;
import br.com.treinamento.arquitetura_spring.montadora.HondaHRV;
import br.com.treinamento.arquitetura_spring.montadora.Motor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carros")
public class TesteFabricaController {

    @Autowired
    //@Qualifier("motorEletrico")
    private Motor motor;

    @PostMapping
    public CarroStatus ligarCarro(@RequestBody Chave chave) {
        var carro = new HondaHRV(motor);
        return carro.darIgnicao(chave);
    }
}
