package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.LangueCandidatController;
import net.atos.alif.dto.LangueCandidatDTO;
import net.atos.alif.services.LangueCandidatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class LangueCandidatControllerImpl implements LangueCandidatController {

    private final LangueCandidatService langueCandidatService;

    @Override
    public ResponseEntity<LangueCandidatDTO> createLangueCandidat(LangueCandidatDTO langueCandidatDTO) throws Exception {
        log.debug("REST request to create a LangueCandidatDTO object : {} ", langueCandidatDTO);
        LangueCandidatDTO aLangueCandidatDTO = langueCandidatService.createLangueCandidat(langueCandidatDTO);
        return new ResponseEntity<>(aLangueCandidatDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<LangueCandidatDTO> updateLangueCandidat(LangueCandidatDTO langueCandidatDTO) throws Exception {
        log.debug("REST request to update the LangueCandidatDTO object : {} ", langueCandidatDTO);
        LangueCandidatDTO aLangueCandidatDTO = langueCandidatService.updateLangueCandidat(langueCandidatDTO);
        return new ResponseEntity<>(aLangueCandidatDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<LangueCandidatDTO>> findAllLangueCandidats() {
        log.debug("findLangueCandidatDTOAlls() - REST request to get ALL LangueCandidatDTOs ");
        List<LangueCandidatDTO> aLangueCandidatDTOS = langueCandidatService.findAllLangueCandidats();
        return new ResponseEntity<>(aLangueCandidatDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<LangueCandidatDTO> findLangueCandidatById(Long id) {
        log.debug("findLangueCandidatDTOById() - REST request to get LangueCandidatDTO with id: {}", id);
        LangueCandidatDTO aLangueCandidatDTO = langueCandidatService.findLangueCandidatById(id);
        return new ResponseEntity<>(aLangueCandidatDTO, HttpStatus.OK);
    }

    @Override
    public void deleteLangueCandidat(Long id) {
        log.debug("deleteLangueCandidatDTO() - REST request to delete LangueCandidatDTO with id: {}", id);
        langueCandidatService.deleteLangueCandidat(id);
    }
}
