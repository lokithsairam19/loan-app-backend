package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.OccupationBO;
import com.Loan.LoanApplication.DTO.occupation.OccupationRequestDTO;
import com.Loan.LoanApplication.DTO.occupation.OccupationResponseDTO;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Exception.OccupationException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OccupationService {

    private final OccupationBO bo;

    public ResponseObject addOccupation(OccupationRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            OccupationResponseDTO occupationDTO = bo.addOccupation(dto);
            response.setSuccessMessage("Occupation added successfully");
            response.setOccupationDTO(occupationDTO);
        } catch (OccupationException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in addOccupation", e);
        }
        return response;
    }

    public ResponseObject updateOccupation(int id, OccupationRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            OccupationResponseDTO updatedOccupationDTO = bo.updateOccupation(id, dto);
            response.setSuccessMessage("Occupation updated successfully");
            response.setOccupationDTO(updatedOccupationDTO);
        } catch (OccupationException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in updateOccupation", e);
        }
        return response;
    }

    public ResponseObject deleteOccupation(int id) {
        ResponseObject response = new ResponseObject();
        try {
            bo.deleteOccupation(id);
            response.setSuccessMessage("Occupation with ID " + id + " deleted successfully.");
        } catch (CityException e) {
            response.setFailureMessage("Error deleting Occupation: " + e.getMessage());
            log.error("Error in deleteOccupation", e);
        }
        return response;
    }

    public ResponseObject getOccupationById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            OccupationResponseDTO occupationDTO = bo.getOccupationById(id);
            response.setOccupationDTO(occupationDTO);
        } catch (OccupationException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in getOccupationById", e);
        }
        return response;
    }

    public ResponseObject getAllOccupations() {
        ResponseObject response = new ResponseObject();
        try {
            List<OccupationResponseDTO> occupationDTOs = bo.getAllOccupations();
            response.setOccupationListDTO(occupationDTOs);
        } catch (OccupationException e) {
            response.setFailureMessage("Error fetching occupations: " + e.getMessage());
            log.error("Error in getAllOccupations", e);
        }
        return response;
    }
}