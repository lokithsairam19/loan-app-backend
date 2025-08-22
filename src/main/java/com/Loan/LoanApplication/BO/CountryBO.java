package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.CountryRepository;
import com.Loan.LoanApplication.DTO.country.CountryRequestDTO;
import com.Loan.LoanApplication.DTO.country.CountryResponseDTO;

import com.Loan.LoanApplication.Entity.Country;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Exception.CountryException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CountryBO {

    private final CountryRepository countryRepository;

    public CountryResponseDTO addCountry(CountryRequestDTO dto) throws CountryException {
        Country country = mapRequestToEntity(dto);
        validateCountry(country);
        country = countryRepository.save(country);
        return mapEntityToResponse(country);
    }

    public CountryResponseDTO updateCountry(int id, CountryRequestDTO dto) throws CountryException {
        Country existing = countryRepository.findById(id)
                .orElseThrow(() -> new CountryException("Country not found with ID: " + id));
        existing.setCountryName(dto.getCountryName());
        validateCountry(existing);
        existing = countryRepository.save(existing);
        return mapEntityToResponse(existing);
    }

    public void deleteCountry(int id) throws CityException {
        if (!countryRepository.existsById(id)) {
            throw new CityException("City with ID " + id + " not found.");
        }
        countryRepository.deleteById(id);
    }

    public List<CountryResponseDTO> getAllCountries() throws CountryException {
        List<Country> countries = countryRepository.findAll();
        if (countries.isEmpty()) {
            throw new CountryException("No countries found.");
        }
        return countries.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public CountryResponseDTO getCountryById(int id) throws CountryException {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new CountryException("Country not found with ID: " + id));
        return mapEntityToResponse(country);
    }

    private void validateCountry(Country country) throws CountryException {
        if (country.getCountryName() == null || country.getCountryName().trim().isEmpty()) {
            throw new CountryException("Country name is required.");
        }
    }

    private Country mapRequestToEntity(CountryRequestDTO dto) {
        Country country = new Country();
        country.setCountryName(dto.getCountryName());
        return country;
    }

    private CountryResponseDTO mapEntityToResponse(Country country) {
        CountryResponseDTO dto = new CountryResponseDTO();
        dto.setCountryId(country.getCountryId());
        dto.setCountryName(country.getCountryName());
        return dto;
    }
}