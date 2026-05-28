package com.example.aopdemo.hackathon.controller;

import com.example.aopdemo.hackathon.dto.GamingGearPatchDto;
import com.example.aopdemo.hackathon.dto.GamingGearReposiveDto;
import com.example.aopdemo.hackathon.dto.GamingGearRequestDto;
import com.example.aopdemo.hackathon.service.GameGearService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/gears")
@RequiredArgsConstructor
public class GamingGearController {

    private final GameGearService gameGearService;

     @PostMapping
     public ResponseEntity<GamingGearReposiveDto> createMedication(@Valid @RequestBody GamingGearRequestDto gamingGearRequestDTO){
         GamingGearReposiveDto gamingGearReposiveDto = gameGearService.createGear(gamingGearRequestDTO);
         return ResponseEntity.status(HttpStatus.CREATED).body(gamingGearReposiveDto);
     }

     @GetMapping
     public ResponseEntity<Page<GamingGearReposiveDto>> getAllGears(
            @RequestParam(required = false) String keywork,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size)
     {
         Pageable pageable = PageRequest.of(page, size);
         Page<GamingGearReposiveDto> responses = gameGearService.getGamingGears(pageable, keywork);
         return ResponseEntity.status(HttpStatus.OK).body(responses);
     }

     @PutMapping("/{id}")
     public ResponseEntity<GamingGearReposiveDto>  updateGamingGear(
             @PathVariable Long id,
             @Valid @RequestBody GamingGearRequestDto gamingGearRequestDTO
     ){GamingGearReposiveDto gamingGearResponseDTO = gameGearService.updateGamingGear(id, gamingGearRequestDTO);
         return ResponseEntity.status(HttpStatus.OK).body(gamingGearResponseDTO);
     }

     @PatchMapping("{id}")
     public ResponseEntity<GamingGearReposiveDto>  patchGamingGear(
            @PathVariable Long id,
            @Valid @RequestBody GamingGearPatchDto gamingGearPatchDTO
     ){GamingGearReposiveDto gamingGearResponseDTO = gameGearService.patchGamingGear(id, gamingGearPatchDTO);
         return ResponseEntity.status(HttpStatus.OK).body(gamingGearResponseDTO);
     }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGamingGear(
            @PathVariable Long id
    ){
         gameGearService.deleteGamingGear(id);
         return ResponseEntity.status(HttpStatus.OK).build();
     }
}
