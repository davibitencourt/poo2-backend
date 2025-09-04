package br.edu.ifgoias.academico.resources;

import br.edu.ifgoias.academico.dto.AlunoDTO;
import br.edu.ifgoias.academico.dto.CursoDTO;
import br.edu.ifgoias.academico.dto.PageDTO;
import br.edu.ifgoias.academico.services.AlunoService;
import br.edu.ifgoias.academico.services.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/alunos")
public class AlunoResource {

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private CursoService cursoService;

    @GetMapping
    @Operation(summary = "Listar todos os alunos")
    public ResponseEntity<PageDTO<AlunoDTO>> listarAlunos(@RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "10") int size,
                                                         @RequestParam(defaultValue = "") String search) {

        Page<AlunoDTO> pageAlunos = alunoService.listarAlunos(page, size, search);

        PageDTO<AlunoDTO> pageDTO = new PageDTO<>(
                pageAlunos.getContent(),
                pageAlunos.getTotalPages(),
                pageAlunos.getTotalElements(),
                pageAlunos.getSize(),
                pageAlunos.getNumber()
        );

        return ResponseEntity.status(HttpStatus.OK).body(pageDTO);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno por ID")
    public ResponseEntity<AlunoDTO> alunoById(@PathVariable Integer id) {
        try {
            AlunoDTO alunoDTO = alunoService.alunoById(id);
            return ResponseEntity.status(HttpStatus.OK).body(alunoDTO);
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Criar um novo aluno")
    public ResponseEntity<AlunoDTO> alunoInserir(@Valid @RequestBody AlunoDTO a) {
        AlunoDTO alunoDTO = alunoService.alunoInserir(a);
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um aluno existente")
    public ResponseEntity<AlunoDTO> alunoAlterar(@PathVariable Integer id, @Valid @RequestBody AlunoDTO a) {
        try {
            AlunoDTO alunoDTO = alunoService.alunoAlterar(id, a);
            return ResponseEntity.status(HttpStatus.OK).body(alunoDTO);
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir um aluno")
    public ResponseEntity<String> alunoDeletar(@PathVariable Integer id) {
        try {
            alunoService.alunoDeletar(id);
            return ResponseEntity.status(HttpStatus.OK).body("{\"idCurso\":" + id + "}");
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @GetMapping("find-all-curso-by-id/{id}")
    @Operation(summary = "Buscar aluno por ID")
    public ResponseEntity<List<CursoDTO>> cursoByIdAluno(@PathVariable Long id) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(cursoService.findAllByAlunoId(id));
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

}
