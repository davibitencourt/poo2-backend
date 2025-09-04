package br.edu.ifgoias.academico.dto;

import br.edu.ifgoias.academico.entities.Curso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class AlunoDTO {
	
	private Integer idaluno;
	
	@NotNull(message = "O nome do aluno é obrigatório")
	@Size(max = 100, message = "O nome do aluno deve ter no máximo 100 caracteres")
	@NotBlank(message = "O nome do aluno é obrigatório")
	private String nome;

	@NotNull(message = "O sexo do aluno é obrigatório")
	@Size(max = 100, message = "O sexo do aluno deve ter no máximo 100 caracteres")
	@NotBlank(message = "O sexo do aluno é obrigatório")
	private String sexo;

	private LocalDate dt_nasc;

	private List<Curso> cursos = new ArrayList<>();

}
