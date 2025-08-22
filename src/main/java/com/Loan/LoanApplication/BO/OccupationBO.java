package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.OccupationRepository;
import com.Loan.LoanApplication.DTO.occupation.OccupationRequestDTO;
import com.Loan.LoanApplication.DTO.occupation.OccupationResponseDTO;
import com.Loan.LoanApplication.Entity.Occupation;
import com.Loan.LoanApplication.Exception.CityException;
import com.Loan.LoanApplication.Exception.OccupationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class OccupationBO {

    private final OccupationRepository occupationRepository;

    public OccupationResponseDTO addOccupation(OccupationRequestDTO dto) throws OccupationException {
        Occupation occupation = mapRequestToEntity(dto);
        validateOccupation(occupation);
        occupation = occupationRepository.save(occupation);
        return mapEntityToResponse(occupation);
    }

    public OccupationResponseDTO updateOccupation(int id, OccupationRequestDTO dto) throws OccupationException {
        Occupation existing = occupationRepository.findById(id)
                .orElseThrow(() -> new OccupationException("Occupation not found with ID: " + id));

        existing.setOccupationName(dto.getOccupationName());
        validateOccupation(existing);
        existing = occupationRepository.save(existing);
        return mapEntityToResponse(existing);
    }

    public void deleteOccupation(int id) throws CityException {
        if (!occupationRepository.existsById(id)) {
            throw new CityException("City with ID " + id + " not found.");
        }
        occupationRepository.deleteById(id);
    }

    public List<OccupationResponseDTO> getAllOccupations() throws OccupationException {
        List<Occupation> occupations = occupationRepository.findAll();
        if (occupations.isEmpty()) {
            throw new OccupationException("No occupations found.");
        }
        return occupations.stream().map(this::mapEntityToResponse).collect(Collectors.toList());
    }

    public OccupationResponseDTO getOccupationById(int id) throws OccupationException {
        Occupation occupation = occupationRepository.findById(id)
                .orElseThrow(() -> new OccupationException("Occupation not found with ID: " + id));
        return mapEntityToResponse(occupation);
    }

    private void validateOccupation(Occupation occupation) throws OccupationException {
        if (occupation.getOccupationName() == null || occupation.getOccupationName().trim().isEmpty()) {
            throw new OccupationException("Occupation name is required.");
        }
    }

    private Occupation mapRequestToEntity(OccupationRequestDTO dto) {
        Occupation occupation = new Occupation();
        occupation.setOccupationName(dto.getOccupationName());
        return occupation;
    }

    private OccupationResponseDTO mapEntityToResponse(Occupation occupation) {
        OccupationResponseDTO dto = new OccupationResponseDTO();
        dto.setOccupationId(occupation.getOccupationId());
        dto.setOccupationName(occupation.getOccupationName());
        return dto;
    }
}