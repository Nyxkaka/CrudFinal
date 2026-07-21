package br.edu.ifrn.sc.info.pabd.projetofinal.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String cpf;
    private String nome;
    private String dataDeNascimento;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;

    private String turno;
    private String possuiComputador;
    private String possuiInternet;

    public Aluno() {
    }

    public Aluno(String cpf, String nome, String dataDeNascimento,
                 Curso curso, String turno, String possuiComputador,
                 String possuiInternet) {
        this.cpf = cpf;
        this.nome = nome;
        this.dataDeNascimento = dataDeNascimento;
        this.curso = curso;
        this.turno = turno;
        this.possuiComputador = possuiComputador;
        this.possuiInternet = possuiInternet;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(String dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getPossuiComputador() {
        return possuiComputador;
    }

    public void setPossuiComputador(String possuiComputador) {
        this.possuiComputador = possuiComputador;
    }

    public String getPossuiInternet() {
        return possuiInternet;
    }

    public void setPossuiInternet(String possuiInternet) {
        this.possuiInternet = possuiInternet;
    }
}