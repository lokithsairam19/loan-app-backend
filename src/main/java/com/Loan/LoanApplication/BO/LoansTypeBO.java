package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.LoansTypeRepository;
import com.Loan.LoanApplication.DTO.loansType.LoansTypeRequestDTO;
import com.Loan.LoanApplication.DTO.loansType.LoansTypeResponseDTO;
import com.Loan.LoanApplication.Entity.LoansType;
import com.Loan.LoanApplication.Exception.LoansTypeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class LoansTypeBO {

    private final LoansTypeRepository repo;

    public LoansTypeResponseDTO addLoansType(LoansTypeRequestDTO dto) throws LoansTypeException {
        LoansType type = mapRequestToEntity(dto);
        validate(type);
        return mapEntityToResponse(repo.save(type));
    }

    public LoansTypeResponseDTO updateLoansType(int id, LoansTypeRequestDTO dto) throws LoansTypeException {
        LoansType existing = repo.findById(id)
                .orElseThrow(() -> new LoansTypeException("Loans Type not found with ID: " + id));
        existing.setTypeName(dto.getTypeName());
        validate(existing);
        return mapEntityToResponse(repo.save(existing));
    }

    public List<LoansTypeResponseDTO> getAllLoansTypes() throws LoansTypeException {
        List<LoansType> list = repo.findAll();
        if (list.isEmpty()) {
            throw new LoansTypeException("No Loans types found.");
        }
        return list.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public LoansTypeResponseDTO getLoansTypeById(int id) throws LoansTypeException {
        LoansType type = repo.findById(id)
                .orElseThrow(() -> new LoansTypeException("Loans Type not found with ID: " + id));
        return mapEntityToResponse(type);
    }

    private void validate(LoansType type) throws LoansTypeException {
        if (type.getTypeName() == null || type.getTypeName().trim().isEmpty()) {
            throw new LoansTypeException("Type name is required.");
        }
    }

    private LoansType mapRequestToEntity(LoansTypeRequestDTO dto) {
        LoansType type = new LoansType();
        type.setTypeName(dto.getTypeName());
        return type;
    }

    private LoansTypeResponseDTO mapEntityToResponse(LoansType type) {
        LoansTypeResponseDTO dto = new LoansTypeResponseDTO();
        dto.setTypeId(type.getTypeId());
        dto.setTypeName(type.getTypeName());
        return dto;
    }
}
