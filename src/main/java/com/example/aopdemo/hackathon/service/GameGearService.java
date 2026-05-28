package com.example.aopdemo.hackathon.service;

import com.example.aopdemo.hackathon.dto.GamingGearPatchDto;
import com.example.aopdemo.hackathon.dto.GamingGearReposiveDto;
import com.example.aopdemo.hackathon.dto.GamingGearRequestDto;
import com.example.aopdemo.hackathon.entity.GamingGear;
import com.example.aopdemo.hackathon.exception.ResourceNotFoundException;
import com.example.aopdemo.hackathon.repository.GameGearRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameGearService {
    
    private final GameGearRepository gameGearRepository;

    public GamingGearReposiveDto createGear(GamingGearRequestDto requestDto) {
        GamingGear g = GamingGear.builder()
                .productName(requestDto.getProductName())
                .serialCode(requestDto.getSerialCode())
                .price(requestDto.getPrice())
                .type(requestDto.getType())
                .isDelete(false)
                .build();

        return mapToResponseDTO(gameGearRepository.save(g));
    }

    public Page<GamingGearReposiveDto> getGamingGears(Pageable pageable, String keyword) {
            Page<GamingGear> gamingGears;

            if(keyword != null && !keyword.trim().isEmpty()) {
                gamingGears = gameGearRepository.searchByKeyword(keyword, pageable);
            }else  {
                gamingGears = gameGearRepository.findByIsDeleteFalse(pageable);
            }
            return gamingGears.map(this::mapToResponseDTO);
    }

    public GamingGearReposiveDto updateGamingGear(Long id, GamingGearRequestDto requestDto) {
            GamingGear existingGamingGear =gameGearRepository.findByIdAndIsDeleteFalse(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thiết bị id: " + id));

            existingGamingGear.setProductName(requestDto.getProductName());
            existingGamingGear.setPrice(requestDto.getPrice());
            existingGamingGear.setSerialCode(requestDto.getSerialCode());
            existingGamingGear.setType(requestDto.getType());

            return mapToResponseDTO(gameGearRepository.save(existingGamingGear));
    }

    public GamingGearReposiveDto patchGamingGear(Long id, GamingGearPatchDto patchDto) {
        GamingGear existingGamingGear =gameGearRepository.findByIdAndIsDeleteFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thiết bị id: " + id));

        if(patchDto.getProductName() != null && !patchDto.getProductName().trim().isEmpty()) {
            existingGamingGear.setProductName(patchDto.getProductName());
        }

        if(patchDto.getPrice() != null) {
            existingGamingGear.setPrice(patchDto.getPrice());
        }

        if(patchDto.getSerialCode() != null && !patchDto.getSerialCode().trim().isEmpty()) {
            existingGamingGear.setSerialCode(patchDto.getSerialCode());
        }

        if(patchDto.getType() != null) {
            existingGamingGear.setType(patchDto.getType());
        }

        return mapToResponseDTO(gameGearRepository.save(existingGamingGear));
    }

    public void deleteGamingGear(Long id) {
        GamingGear existingGamingGear =gameGearRepository.findByIdAndIsDeleteFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thiết bị id: " + id));

        existingGamingGear.setIsDelete(true);
        gameGearRepository.save(existingGamingGear);
    }


    private GamingGearReposiveDto mapToResponseDTO(GamingGear medication) {
            GamingGearReposiveDto responseDTO = new GamingGearReposiveDto();
            responseDTO.setId(medication.getId());
            responseDTO.setProductName(medication.getProductName());
            responseDTO.setSerialCode(medication.getSerialCode());
            responseDTO.setType(medication.getType());
            responseDTO.setPrice(medication.getPrice());
            return responseDTO;
    }
}
