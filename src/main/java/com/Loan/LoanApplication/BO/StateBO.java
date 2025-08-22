package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.StateRepository;
import com.Loan.LoanApplication.DTO.state.StateRequestDTO;
import com.Loan.LoanApplication.DTO.state.StateResponseDTO;
import com.Loan.LoanApplication.Entity.State;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Exception.StateException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class StateBO {

    private final StateRepository stateRepository;

    public StateResponseDTO addState(StateRequestDTO dto) throws StateException {
        State state = mapRequestToEntity(dto);
        validateState(state);
        state = stateRepository.save(state);
        return mapEntityToResponse(state);
    }

    public StateResponseDTO updateState(int id, StateRequestDTO dto) throws StateException {
        State existing = stateRepository.findById(id)
                .orElseThrow(() -> new StateException("State not found with ID: " + id));

        existing.setStateName(dto.getStateName());
        validateState(existing);
        existing = stateRepository.save(existing);
        return mapEntityToResponse(existing);
    }

    public void deleteState(int id) throws CityException {
        if (!stateRepository.existsById(id)) {
            throw new CityException("City with ID " + id + " not found.");
        }
        stateRepository.deleteById(id);
    }

    public List<StateResponseDTO> getAllStates() throws StateException {
        List<State> states = stateRepository.findAll();
        if (states.isEmpty()) {
            throw new StateException("No states found.");
        }
        return states.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public StateResponseDTO getStateById(int id) throws StateException {
        State state = stateRepository.findById(id)
                .orElseThrow(() -> new StateException("State not found with ID: " + id));
        return mapEntityToResponse(state);
    }

    private void validateState(State state) throws StateException {
        if (state.getStateName() == null || state.getStateName().trim().isEmpty()) {
            throw new StateException("State name is required.");
        }
    }

    private State mapRequestToEntity(StateRequestDTO dto) {
        State state = new State();
        state.setStateName(dto.getStateName());
        return state;
    }

    private StateResponseDTO mapEntityToResponse(State state) {
        StateResponseDTO dto = new StateResponseDTO();
        dto.setStateId(state.getStateId());
        dto.setStateName(state.getStateName());
        return dto;
    }
}