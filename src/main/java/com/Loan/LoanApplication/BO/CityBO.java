package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.CityRepository;
import com.Loan.LoanApplication.DTO.city.CityRequestDTO;
import com.Loan.LoanApplication.DTO.city.CityResponseDTO;
import com.Loan.LoanApplication.Entity.City;
import com.Loan.LoanApplication.Exception.CityException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CityBO {

    private final CityRepository cityRepository;

    public CityResponseDTO  addCity(CityRequestDTO dto) throws CityException {
        City city = mapRequestToEntity(dto);
        validateCity(city);
        city = cityRepository.save(city);
        return mapEntityToResponse(city);
    }

    public CityResponseDTO  updateCity(int id, CityRequestDTO dto) throws CityException {
        City existing = cityRepository.findById(id)
                .orElseThrow(() -> new CityException("City not found with ID: " + id));

        existing.setCityName(dto.getCityName());
        validateCity(existing);
        existing = cityRepository.save(existing);
        return mapEntityToResponse(existing);
    }

    public void deleteCity(int id) throws CityException {
        if (!cityRepository.existsById(id)) {
            throw new CityException("City with ID " + id + " not found.");
        }
        cityRepository.deleteById(id);
    }

    public List<CityResponseDTO> getAllCities() throws CityException {
        List<City> cities = cityRepository.findAll();
        if (cities.isEmpty()) {
            throw new CityException("No cities found.");
        }
        return cities.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public CityResponseDTO getCityById(int id) throws CityException {
        City city = cityRepository.findById(id)
                .orElseThrow(() -> new CityException("City not found with ID: " + id));
        return mapEntityToResponse(city);
    }

    private void validateCity(City city) throws CityException {
        if (city.getCityName() == null || city.getCityName().trim().isEmpty())
            throw new CityException("City name is required.");
    }

    private City mapRequestToEntity(CityRequestDTO dto) {
        City city = new City();
        city.setCityName(dto.getCityName());
        return city;
    }

    private CityResponseDTO mapEntityToResponse(City city) {
        CityResponseDTO dto = new CityResponseDTO();
        dto.setCityId(city.getCityId());
        dto.setCityName(city.getCityName());
        return dto;
    }
}
