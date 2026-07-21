package br.edu.ifrn.sc.info.pabd.projetofinal.repository;

import br.edu.ifrn.sc.info.pabd.projetofinal.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    Aluno findByCpf(String cpf);

}