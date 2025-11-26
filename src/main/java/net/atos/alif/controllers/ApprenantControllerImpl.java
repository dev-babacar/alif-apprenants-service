package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ApprenantController;
import net.atos.alif.dto.ApprenantDTO;
import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.services.ApprenantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ApprenantControllerImpl implements ApprenantController {

    private final ApprenantService apprenantService;

    @Override
    public ResponseEntity<ApprenantDTO> createApprenant(ApprenantDTO apprenantDTO) throws Exception {
        log.debug("REST request to create a ApprenantDTO object : {} ", apprenantDTO);
        ApprenantDTO aApprenantDTO = apprenantService.createApprenant(apprenantDTO);
        return new ResponseEntity<>(aApprenantDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ApprenantDTO> updateApprenant(ApprenantDTO apprenantDTO) throws Exception {
        log.debug("REST request to update the ApprenantDTO object : {} ", apprenantDTO);
        ApprenantDTO aApprenantDTO = apprenantService.updateApprenant(apprenantDTO);
        return new ResponseEntity<>(aApprenantDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ApprenantDTO>> findAllApprenants() {
        log.debug("findApprenantDTOAlls() - REST request to get ALL ApprenantDTOs ");
        List<ApprenantDTO> aApprenantDTOS = apprenantService.findAllApprenants();
        return new ResponseEntity<>(aApprenantDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ApprenantDTO> findApprenantById(Long id) {
        log.debug("findApprenantDTOById() - REST request to get ApprenantDTO with id: {}", id);
        ApprenantDTO aApprenantDTO = apprenantService.findApprenantById(id);
        return new ResponseEntity<>(aApprenantDTO, HttpStatus.OK);
    }

    @Override
    public void deleteApprenant(Long id) {
        log.debug("deleteApprenantDTO() - REST request to delete ApprenantDTO with id: {}", id);
        apprenantService.deleteApprenant(id);
    }
    // Start user code

    @Override
    public ResponseEntity<ApprenantDTO> findApprenantByMatricule(String matricule) {
        log.debug("findApprenantByMatricule() - REST request to get ApprenantDTO with matricule: {}", matricule);
        ApprenantDTO aApprenantDTO =  apprenantService.findApprenantByMatricule(matricule);
        if (aApprenantDTO == null){
            return null;
        }
        return new ResponseEntity<>(aApprenantDTO, HttpStatus.OK);

    }

    @Override
    public ResponseEntity<Page<ApprenantDTO>> findAllApprenantsPageable(Pageable pageable) {
        log.debug("findAllApprenantsPageable() - REST request to get paginated ApprenantDTOs");
        Page<ApprenantDTO> aApprenantDTO = apprenantService.findAllApprenantsPageable(pageable);
        return new ResponseEntity<>(aApprenantDTO, HttpStatus.OK);
    }

    // End user code

}
