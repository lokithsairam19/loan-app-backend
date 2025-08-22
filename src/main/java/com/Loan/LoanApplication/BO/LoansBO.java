package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.CoverageRepository;
import com.Loan.LoanApplication.DAO.CustomerRepository;
import com.Loan.LoanApplication.DAO.loansRepository;
import com.Loan.LoanApplication.DAO.LoansTypeRepository;
import com.Loan.LoanApplication.DTO.loans.LoansRequestDTO;
import com.Loan.LoanApplication.DTO.loans.LoansResponseDTO;
import com.Loan.LoanApplication.Entity.Coverage;
import com.Loan.LoanApplication.Entity.Customer;
import com.Loan.LoanApplication.Entity.Loans;
import com.Loan.LoanApplication.Entity.LoansType;
import com.Loan.LoanApplication.Exception.LoansException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class LoansBO {

    private final loansRepository repository;
    private final CustomerRepository customerRepository;
    private final CoverageRepository coverageRepository;
    private final LoansTypeRepository loansTypeRepository;

    public LoansResponseDTO addLoan(LoansRequestDTO dto) throws LoansException {
        Loans loans = mapRequestToEntity(dto);
        validateLoan(loans);
        loans = repository.save(loans);
        return mapEntityToResponse(loans);
    }

    public LoansResponseDTO getLoanById(int id) throws LoansException {
        Loans loans = repository.findById(id)
                .orElseThrow(() -> new LoansException("Loans not found with ID: " + id));
        return mapEntityToResponse(loans);
    }

    public List<LoansResponseDTO> getAllLoans() throws LoansException {
        List<Loans> policies = repository.findAll();
        if (policies.isEmpty()) {
            throw new LoansException("No policies found.");
        }
        return policies.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public List<LoansResponseDTO> getLoansByCustomerId(int customerId) throws LoansException {
        List<Loans> policies = repository.findByCustomerCustomerId(customerId);
        if (policies.isEmpty()) {
            throw new LoansException("No policies found for Customer ID: " + customerId);
        }
        return policies.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    private void validateLoan(Loans loans) throws LoansException {
        if (loans.getLoanNumber() == null || loans.getLoanNumber().isEmpty()) {
            throw new LoansException("Loans number cannot be blank.");
        }
        if (loans.getPremium() <= 0) {
            throw new LoansException("Premium must be greater than zero.");
        }
        if (loans.getCoverage() == null) throw new LoansException("Coverage is required.");
        if (loans.getLoansType() == null) throw new LoansException("Loans Type is required.");
        if (loans.getCustomer() == null) throw new LoansException("Customer is required.");
    }

    private Loans mapRequestToEntity(LoansRequestDTO dto) throws LoansException {
        Coverage coverage = coverageRepository.findById(dto.getCoverageId())
                .orElseThrow(() -> new LoansException("Coverage not found with ID: " + dto.getCoverageId()));
        LoansType loansType = loansTypeRepository.findById(dto.getPolicyTypeId())
                .orElseThrow(() -> new LoansException("Loans Type not found with ID: " + dto.getPolicyTypeId()));
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new LoansException("Customer not found with ID: " + dto.getCustomerId()));

        Loans loans = new Loans();
        loans.setLoanNumber(dto.getLoanNumber());
        loans.setPremium(dto.getPremium());
        loans.setCoverage(coverage);
        loans.setLoansType(loansType);
        loans.setCustomer(customer);
        return loans;
    }

    private LoansResponseDTO mapEntityToResponse(Loans loans) {
        LoansResponseDTO dto = new LoansResponseDTO();
        dto.setLoanId(loans.getLoanId());
        dto.setLoanNumber(loans.getLoanNumber());
        dto.setPremium(loans.getPremium());
        dto.setCoverageId(loans.getCoverage().getCoverageId());
        dto.setLoanTypeId(loans.getLoansType().getTypeId());
        dto.setCustomerId(loans.getCustomer().getCustomerId());
        dto.setCreatedAt(
                loans.getCreatedAt() != null ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(loans.getCreatedAt()) : null
        );
        dto.setUpdatedAt(
                loans.getUpdatedAt() != null ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(loans.getUpdatedAt()) : null
        );

        return dto;
    }
}
