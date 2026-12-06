package br.com.senai.reservas.service;

import br.com.senai.reservas.dto.CancelamentoResponseDTO;
import br.com.senai.reservas.dto.ReservaRequestDTO;
import br.com.senai.reservas.dto.ReservaResponseDTO;
import br.com.senai.reservas.exception.ConflitoException;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.exception.RegraNegocioException;
import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.Sala;
import br.com.senai.reservas.model.StatusReserva;
import br.com.senai.reservas.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final SalaService salaService;

    public ReservaService(ReservaRepository reservaRepository, SalaService salaService) {
        this.reservaRepository = reservaRepository;
        this.salaService = salaService;
    }

    @Transactional
    public ReservaResponseDTO cadastrar(ReservaRequestDTO request) {
        Sala sala = salaService.buscarEntidade(request.getSalaId());           // 404 se não existir
        validarRegras(request, sala, null, true);

        Reserva reserva = new Reserva();
        preencher(reserva, request, sala);
        reserva.setStatus(StatusReserva.AGENDADA);                          // o cliente nunca define o status
        return ReservaResponseDTO.de(reservaRepository.save(reserva));
    }

    @Transactional(readOnly = true)
    public List<ReservaResponseDTO> listar(Long salaId, StatusReserva status) {
        List<Reserva> reservas;
        if (salaId != null && status != null) {
            reservas = reservaRepository.findBySalaIdAndStatus(salaId, status);
        } else if (salaId != null) {
            reservas = reservaRepository.findBySalaId(salaId);
        } else if (status != null) {
            reservas = reservaRepository.findByStatus(status);
        } else {
            reservas = reservaRepository.findAll();
        }
        return reservas.stream().map(ReservaResponseDTO::de).toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponseDTO buscarPorId(Long id) {
        return ReservaResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public ReservaResponseDTO atualizar(Long id, ReservaRequestDTO request) {
        Reserva reserva = buscarEntidade(id);                               // 404 se a reserva não existir
        Sala sala = salaService.buscarEntidade(request.getSalaId());           // 404 se a sala não existir

        // Reserva cancelada/concluída não ocupa a sala, então não faz sentido checar conflito para ela
        boolean verificarConflito = reserva.getStatus() == StatusReserva.AGENDADA;
        validarRegras(request, sala, id, verificarConflito);

        preencher(reserva, request, sala);                                  // id e status são preservados
        return ReservaResponseDTO.de(reservaRepository.save(reserva));
    }

    @Transactional
    public CancelamentoResponseDTO cancelar(Long id) {
        Reserva reserva = buscarEntidade(id);

        if (reserva.getStatus() == StatusReserva.CANCELADA) {
            throw new ConflitoException("A reserva já está cancelada");
        }
        if (reserva.getStatus() == StatusReserva.CONCLUIDA) {
            throw new ConflitoException("Uma reserva concluída não pode ser cancelada");
        }

        reserva.setStatus(StatusReserva.CANCELADA);
        return CancelamentoResponseDTO.de(reservaRepository.save(reserva));
    }

    // ------------------------------------------------------------------

    private Reserva buscarEntidade(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Reserva não encontrada: " + id));
    }

    /**
     * @param reservaIdAtual id da reserva sendo atualizada (null no cadastro)
     */
    private void validarRegras(ReservaRequestDTO request, Sala sala, Long reservaIdAtual, boolean verificarConflito) {
        if (!sala.isAtiva()) {
            throw new RegraNegocioException("A sala está inativa para novas reservas");
        }
        if (request.getQuantidadeParticipantes() > sala.getCapacidade()) {
            throw new RegraNegocioException("A quantidade de participantes (" + request.getQuantidadeParticipantes()
                    + ") ultrapassa a capacidade da sala (" + sala.getCapacidade() + ")");
        }
        if (!request.getDataHoraInicio().isBefore(request.getDataHoraFim())) {
            throw new RegraNegocioException("O início deve ser anterior ao término");
        }
        if (verificarConflito && existeConflito(request, sala, reservaIdAtual)) {
            throw new ConflitoException("Já existe uma reserva agendada para esta sala neste horário");
        }
    }

    private boolean existeConflito(ReservaRequestDTO request, Sala sala, Long reservaIdAtual) {
        // Só reservas AGENDADAS bloqueiam o horário: canceladas e concluídas são ignoradas
        if (reservaIdAtual == null) {
            return reservaRepository.existeConflito(
                    sala.getId(), StatusReserva.AGENDADA,
                    request.getDataHoraInicio(), request.getDataHoraFim());
        }
        return reservaRepository.existeConflitoExceto(
                sala.getId(), reservaIdAtual, StatusReserva.AGENDADA,
                request.getDataHoraInicio(), request.getDataHoraFim());
    }

    private void preencher(Reserva reserva, ReservaRequestDTO request, Sala sala) {
        reserva.setResponsavel(request.getResponsavel());
        reserva.setEmailResponsavel(request.getEmailResponsavel());
        reserva.setQuantidadeParticipantes(request.getQuantidadeParticipantes());
        reserva.setDataHoraInicio(request.getDataHoraInicio());
        reserva.setDataHoraFim(request.getDataHoraFim());
        reserva.setFinalidade(request.getFinalidade());
        reserva.setSala(sala);
    }
}
