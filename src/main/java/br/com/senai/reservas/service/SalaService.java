package br.com.senai.reservas.service;

import br.com.senai.reservas.dto.SalaRequestDTO;
import br.com.senai.reservas.dto.SalaResponseDTO;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.model.Sala;
import br.com.senai.reservas.repository.SalaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    @Transactional
    public SalaResponseDTO cadastrar(SalaRequestDTO request) {
        Sala sala = new Sala();
        sala.setNome(request.getNome());
        sala.setLocalizacao(request.getLocalizacao());
        sala.setCapacidade(request.getCapacidade());
        // Se "ativa" não vier no JSON, assume ativa
        sala.setAtiva(request.getAtiva() == null || request.getAtiva());
        return SalaResponseDTO.de(salaRepository.save(sala));
    }

    @Transactional(readOnly = true)
    public List<SalaResponseDTO> listar() {
        return salaRepository.findAll().stream().map(SalaResponseDTO::de).toList();
    }

    @Transactional(readOnly = true)
    public SalaResponseDTO buscarPorId(Long id) {
        return SalaResponseDTO.de(buscarEntidade(id));
    }

    // Usado também pelo ReservaService
    public Sala buscarEntidade(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sala não encontrada: " + id));
    }
}
