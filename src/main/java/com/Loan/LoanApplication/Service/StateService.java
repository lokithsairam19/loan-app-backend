package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.StateBO;
import com.Loan.LoanApplication.DTO.state.StateRequestDTO;
import com.Loan.LoanApplication.DTO.state.StateResponseDTO;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Exception.StateException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StateService {

    private final StateBO bo;

    public ResponseObject addState(StateRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            StateResponseDTO stateDTO = bo.addState(dto);
            response.setSuccessMessage("State added successfully");
            response.setStateDTO(stateDTO);
        } catch (StateException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in addState", e);
        }
        return response;
    }

    public ResponseObject updateState(int id, StateRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            StateResponseDTO updatedStateDTO = bo.updateState(id, dto);
            response.setSuccessMessage("State updated successfully");
            response.setStateDTO(updatedStateDTO);
        } catch (StateException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in updateState", e);
        }
        return response;
    }

    public ResponseObject deleteState(int id) {
        ResponseObject response = new ResponseObject();
        try {
            bo.deleteState(id);
            response.setSuccessMessage("State with ID " + id + " deleted successfully.");
        } catch (CityException e) {
            response.setFailureMessage("Error deleting State: " + e.getMessage());
            log.error("Error in deleteState", e);
        }
        return response;
    }

    public ResponseObject getStateById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            StateResponseDTO stateDTO = bo.getStateById(id);
            response.setStateDTO(stateDTO);
        } catch (StateException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in getStateById", e);
        }
        return response;
    }

    public ResponseObject getAllStates() {
        ResponseObject response = new ResponseObject();
        try {
            List<StateResponseDTO> stateDTOs = bo.getAllStates();
            response.setStateListDTO(stateDTOs);
        } catch (StateException e) {
            response.setFailureMessage("Error fetching states: " + e.getMessage());
            log.error("Error in getAllStates", e);
        }
        return response;
    }
}