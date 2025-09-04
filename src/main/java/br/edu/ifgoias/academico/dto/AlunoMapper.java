package br.edu.ifgoias.academico.dto;

import br.edu.ifgoias.academico.entities.Aluno;
import br.edu.ifgoias.academico.entities.Curso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AlunoMapper {

	@Mapping(target = "cursos", ignore = true)
	AlunoDTO toDTO(Aluno aluno);
	
	@Mapping(target = "cursos", ignore = true)
	Aluno toEntity(AlunoDTO alunoDTO);
}
