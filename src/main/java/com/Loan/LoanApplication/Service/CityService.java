package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.CityBO;
import com.Loan.LoanApplication.DTO.city.CityRequestDTO;
import com.Loan.LoanApplication.DTO.city.CityResponseDTO;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CityService {

    private final CityBO bo;

    public ResponseObject addCity(CityRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            CityResponseDTO cityDTO = bo.addCity(dto);
            response.setSuccessMessage("City added successfully");
            response.setCityDTO(cityDTO);
        } catch (CityException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in addCity", e);
        }
        return response;
    }

    public ResponseObject updateCity(int id, CityRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            CityResponseDTO updatedCityDTO = bo.updateCity(id, dto);
            response.setSuccessMessage("City updated successfully");
            response.setCityDTO(updatedCityDTO);
        } catch (CityException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in updateCity", e);
        }
        return response;
    }

    public ResponseObject deleteCity(int id) {
        ResponseObject response = new ResponseObject();
        try {
            bo.deleteCity(id);
            response.setSuccessMessage("City with ID " + id + " deleted successfully.");
        } catch (CityException e) {
            response.setFailureMessage("Error deleting city: " + e.getMessage());
            log.error("Error in deleteCity", e);
        }
        return response;
    }

    public ResponseObject getCityById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            CityResponseDTO cityDTO = bo.getCityById(id);
            response.setCityDTO(cityDTO);
        } catch (CityException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in getCityById", e);
        }
        return response;
    }

    public ResponseObject getAllCities() {
        ResponseObject response = new ResponseObject();
        try {
            List<CityResponseDTO> cityDTOs = bo.getAllCities();
            response.setCityListDTO(cityDTOs);
        } catch (CityException e) {
            response.setFailureMessage("Error fetching cities: " + e.getMessage());
            log.error("Error in getAllCities", e);
        }
        return response;
    }
}
