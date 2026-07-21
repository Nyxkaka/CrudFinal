package br.edu.ifrn.sc.info.pabd.projetofinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Aplicacao {
    
    public static void main(String[] args) {
        
        System.setProperty("java.awt.headless", "false");
        ConfigurableApplicationContext contexto = 
                SpringApplication.run(Aplicacao.class, args);
        
        TelaAlunos telaAlunos = contexto.getBean(TelaAlunos.class);
        telaAlunos.setVisible(true);
    }
    
}
