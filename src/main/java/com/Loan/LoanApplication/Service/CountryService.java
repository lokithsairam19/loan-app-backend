package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.CountryBO;
import com.Loan.LoanApplication.DTO.country.CountryRequestDTO;
import com.Loan.LoanApplication.DTO.country.CountryResponseDTO;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Exception.CountryException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryService {

    private final CountryBO bo;

    public ResponseObject addCountry(CountryRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            CountryResponseDTO countryDTO = bo.addCountry(dto);
            response.setSuccessMessage("Country added successfully");
            response.setCountryDTO(countryDTO);
        } catch (CountryException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in addCountry", e);
        }
        return response;
    }

    public ResponseObject updateCountry(int id, CountryRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            CountryResponseDTO updatedCountryDTO = bo.updateCountry(id, dto);
            response.setSuccessMessage("Country updated successfully");
            response.setCountryDTO(updatedCountryDTO);
        } catch (CountryException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in updateCountry", e);
        }
        return response;
    }

    public ResponseObject deleteCountry(int id) {
        ResponseObject response = new ResponseObject();
        try {
            bo.deleteCountry(id);
            response.setSuccessMessage("Country with ID " + id + " deleted successfully.");
        } catch (CityException e) {
            response.setFailureMessage("Error deleting country: " + e.getMessage());
            log.error("Error in deleteCountry", e);
        }
        return response;
    }

    public ResponseObject getCountryById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            CountryResponseDTO countryDTO = bo.getCountryById(id);
            response.setCountryDTO(countryDTO);
        } catch (CountryException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in getCountryById", e);
        }
        return response;
    }

    public ResponseObject getAllCountries() {
        ResponseObject response = new ResponseObject();
        try {
            List<CountryResponseDTO> countryDTOs = bo.getAllCountries();
            response.setCountryListDTO(countryDTOs);
        } catch (CountryException e) {
            response.setFailureMessage("Error fetching countries: " + e.getMessage());
            log.error("Error in getAllCountries", e);
        }
        return response;
    }
}