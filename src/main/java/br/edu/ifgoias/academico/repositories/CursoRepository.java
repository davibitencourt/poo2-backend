package br.edu.ifgoias.academico.repositories;

import br.edu.ifgoias.academico.entities.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {
	
    Page<Curso> findByNomeCursoContainingIgnoreCase(String nomeCurso, Pageable pageable);


    @Query(value = "select c.* from aluno_curso " +
            "         inner join public.curso c on c.idcurso = aluno_curso.idcurso " +
            "         where idaluno = :id"
            , nativeQuery = true)
    List<Curso> findAllCursoByUserId(@Param("id") Long id);
    
}