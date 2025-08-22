package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.CoverageBO;
import com.Loan.LoanApplication.DTO.coverage.CoverageRequestDTO;
import com.Loan.LoanApplication.DTO.coverage.CoverageResponseDTO;
import com.Loan.LoanApplication.Exception.CoverageException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CoverageService {

    private final CoverageBO bo;

    public ResponseObject addCoverage(CoverageRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            CoverageResponseDTO coverageDTO = bo.addCoverage(dto);
            response.setCoverageDTO(coverageDTO);
            response.setSuccessMessage("Coverage added successfully");
        } catch (CoverageException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in addCoverage", e);
        }
        return response;
    }

    public ResponseObject updateCoverage(int id, CoverageRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            CoverageResponseDTO updatedDTO = bo.updateCoverage(id, dto);
            response.setCoverageDTO(updatedDTO);
            response.setSuccessMessage("Coverage updated successfully");
        } catch (CoverageException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in updateCoverage", e);
        }
        return response;
    }

    public ResponseObject getAllCoverages() {
        ResponseObject response = new ResponseObject();
        try {
            List<CoverageResponseDTO> listDTO = bo.getAllCoverages();
            response.setCoverageListDTO(listDTO);
        } catch (CoverageException e) {
            response.setFailureMessage("Error fetching coverage list: " + e.getMessage());
            log.error("Error in getAllCoverages", e);
        }
        return response;
    }

    public ResponseObject getCoverageById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            CoverageResponseDTO coverageDTO = bo.getCoverageById(id);
            response.setCoverageDTO(coverageDTO);
        } catch (CoverageException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in getCoverageById", e);
        }
        return response;
    }
}
