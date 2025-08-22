package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.LoansTypeBO;
import com.Loan.LoanApplication.DTO.loansType.LoansTypeRequestDTO;
import com.Loan.LoanApplication.DTO.loansType.LoansTypeResponseDTO;
import com.Loan.LoanApplication.Exception.LoansTypeException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoansTypeService {

    private final LoansTypeBO bo;

    public ResponseObject add(LoansTypeRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            LoansTypeResponseDTO saved = bo.addLoansType(dto);
            response.setSuccessMessage("Loans Type added successfully");
            response.setLoansTypeDTO(saved);
        } catch (LoansTypeException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Add LoansType failed", e);
        }
        return response;
    }

    public ResponseObject update(int id, LoansTypeRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            LoansTypeResponseDTO updated = bo.updateLoansType(id, dto);
            response.setSuccessMessage("Loans Type updated successfully");
            response.setLoansTypeDTO(updated);
        } catch (LoansTypeException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Update LoansType failed", e);
        }
        return response;
    }

    public ResponseObject getAll() {
        ResponseObject response = new ResponseObject();
        try {
            List<LoansTypeResponseDTO> list = bo.getAllLoansTypes();
            response.setLoansTypeListDTO(list);
        } catch (LoansTypeException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Get all LoansTypes failed", e);
        }
        return response;
    }

    public ResponseObject getById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            LoansTypeResponseDTO pt = bo.getLoansTypeById(id);
            response.setLoansTypeDTO(pt);
        } catch (LoansTypeException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Get LoansType by ID failed", e);
        }
        return response;
    }
}
