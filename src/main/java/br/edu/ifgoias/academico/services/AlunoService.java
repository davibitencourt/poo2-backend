package br.edu.ifgoias.academico.services;

import br.edu.ifgoias.academico.dto.AlunoDTO;
import br.edu.ifgoias.academico.dto.AlunoMapper;
import br.edu.ifgoias.academico.entities.Aluno;
import br.edu.ifgoias.academico.repositories.AlunoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private AlunoMapper alunoMapper;

    @Transactional
    public Page<AlunoDTO> listarAlunos(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size);

        if (search == null || search.isEmpty()) {
            return alunoRepository.findAll(pageable).map(alunoMapper::toDTO);
        } else {
            return alunoRepository.findByNomeContainingIgnoreCase(search, pageable)
                    .map(alunoMapper::toDTO);
        }
    }

    @Transactional
    public AlunoDTO alunoById(Integer id) {
        return alunoRepository.findById(id)
                .map(alunoMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + id));
    }

    @Transactional
    public AlunoDTO alunoInserir(AlunoDTO alunoDTO) {

        if (alunoDTO == null || alunoDTO.getNome() == null) {
            throw new IllegalArgumentException("Dados do aluno inválidos");
        }
        Aluno aluno = alunoMapper.toEntity(alunoDTO);
        alunoRepository.save(aluno);
        return alunoMapper.toDTO(aluno);
    }

    public AlunoDTO alunoAlterar(Integer id, AlunoDTO alunoDTO) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + id));
        aluno.setNome(alunoDTO.getNome());
        aluno.setSexo(alunoDTO.getSexo());
        aluno.setDt_nasc(alunoDTO.getDt_nasc());
        alunoRepository.save(aluno);
        return alunoMapper.toDTO(aluno);
    }

    public void alunoDeletar(Integer id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + id));
        alunoRepository.delete(aluno);
    }
}
