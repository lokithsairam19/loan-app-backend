package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.CoverageRepository;
import com.Loan.LoanApplication.DTO.coverage.CoverageRequestDTO;
import com.Loan.LoanApplication.DTO.coverage.CoverageResponseDTO;
import com.Loan.LoanApplication.Entity.Coverage;
import com.Loan.LoanApplication.Exception.CoverageException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CoverageBO {

    private final CoverageRepository repo;

    public CoverageResponseDTO addCoverage(CoverageRequestDTO dto) throws CoverageException {
        Coverage coverage = mapRequestToEntity(dto);
        validateCoverage(coverage);
        coverage = repo.save(coverage);
        return mapEntityToResponse(coverage);
    }

    public CoverageResponseDTO updateCoverage(int id, CoverageRequestDTO dto) throws CoverageException {
        Coverage existing = repo.findById(id)
                .orElseThrow(() -> new CoverageException("Coverage not found with ID: " + id));
        existing.setCoverageName(dto.getCoverageName());
        validateCoverage(existing);
        existing = repo.save(existing);
        return mapEntityToResponse(existing);
    }

    public List<CoverageResponseDTO> getAllCoverages() throws CoverageException {
        List<Coverage> list = repo.findAll();
        if (list.isEmpty()) {
            throw new CoverageException("No coverages found.");
        }
        return list.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public CoverageResponseDTO getCoverageById(int id) throws CoverageException {
        Coverage coverage = repo.findById(id)
                .orElseThrow(() -> new CoverageException("Coverage not found with ID: " + id));
        return mapEntityToResponse(coverage);
    }

    private Coverage mapRequestToEntity(CoverageRequestDTO dto) {
        Coverage coverage = new Coverage();
        coverage.setCoverageName(dto.getCoverageName());
        return coverage;
    }

    private CoverageResponseDTO mapEntityToResponse(Coverage coverage) {
        CoverageResponseDTO dto = new CoverageResponseDTO();
        dto.setCoverageId(coverage.getCoverageId());
        dto.setCoverageName(coverage.getCoverageName());
        return dto;
    }

    private void validateCoverage(Coverage coverage) throws CoverageException {
        if (coverage.getCoverageName() == null || coverage.getCoverageName().trim().isEmpty()) {
            throw new CoverageException("Coverage name is required.");
        }
    }
}
