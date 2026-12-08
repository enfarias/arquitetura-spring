package br.com.treinamento.arquitetura_spring;

import br.com.treinamento.arquitetura_spring.todos.MailSender;
import br.com.treinamento.arquitetura_spring.todos.TodoEntity;
import br.com.treinamento.arquitetura_spring.todos.TodoRepository;
import br.com.treinamento.arquitetura_spring.todos.TodoService;
import br.com.treinamento.arquitetura_spring.todos.TodoValidator;
import jakarta.persistence.EntityManager;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class ExemploInjecaoDependencia {

    public static void main(String[] args) throws Exception {

         DriverManagerDataSource dataSource = new DriverManagerDataSource();
         dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
         dataSource.setUrl("jdbc:mysql://localhost:3306/test");
         dataSource.setUsername("root");
         dataSource.setPassword("root");
         //JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

         Connection connection = dataSource.getConnection();

         EntityManager entityManager = null;

         TodoRepository repository = null; //new SimpleJpaRepository<TodoEntity, Integer>(null, null);
         TodoValidator todoValidator = new TodoValidator(repository);
         MailSender sender = new MailSender();

         TodoService todoService = new TodoService(repository, todoValidator, sender);


         BeanGerenciado beanGerenciado = new BeanGerenciado(null);
         beanGerenciado.setValidator(todoValidator);
        // if(condicao == true) {
             beanGerenciado.setValidator(todoValidator);
        // }

    }
}
