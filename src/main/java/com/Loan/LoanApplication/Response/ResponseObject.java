package com.Loan.LoanApplication.Response;

import com.Loan.LoanApplication.DTO.country.CountryResponseDTO;
import com.Loan.LoanApplication.DTO.loans.LoansResponseDTO;
import com.Loan.LoanApplication.DTO.occupation.OccupationResponseDTO;
import com.Loan.LoanApplication.DTO.state.StateResponseDTO;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.Loan.LoanApplication.DTO.customer.CustomerResponseDTO;
import com.Loan.LoanApplication.DTO.city.CityResponseDTO;
import com.Loan.LoanApplication.DTO.coverage.CoverageResponseDTO;
import com.Loan.LoanApplication.DTO.loansType.LoansTypeResponseDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseObject {

    private String successMessage;
    private String failureMessage;

    private CustomerResponseDTO customerDTO;
    private List<CustomerResponseDTO> customerListDTO;

    private CityResponseDTO cityDTO;
    private List<CityResponseDTO> cityListDTO;

    private StateResponseDTO stateDTO;
    private List<StateResponseDTO> stateListDTO;

    private CountryResponseDTO countryDTO;
    private List<CountryResponseDTO> countryListDTO;

    private OccupationResponseDTO occupationDTO;
    private List<OccupationResponseDTO> occupationListDTO;

    private LoansResponseDTO loanDTO;
    private List<LoansResponseDTO> loanListDTO;

    private CoverageResponseDTO coverageDTO;
    private List<CoverageResponseDTO> coverageListDTO;

    private LoansTypeResponseDTO loansTypeDTO;
    private List<LoansTypeResponseDTO> loansTypeListDTO;

    private Long customerCount;
}
