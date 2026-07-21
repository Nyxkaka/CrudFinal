package br.edu.ifrn.sc.info.pabd.projetofinal.repository;

import br.edu.ifrn.sc.info.pabd.projetofinal.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

}