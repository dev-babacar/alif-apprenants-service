package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.CandidatController;
import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.services.CandidatService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping
public class CandidatControllerImpl implements CandidatController {

    private final CandidatService candidatService;

    @Override
    public ResponseEntity<CandidatDTO> createCandidat(CandidatDTO candidatDTO) throws Exception {
        log.debug("REST request to create a CandidatDTO object : {} ", candidatDTO);
        CandidatDTO aCandidatDTO = candidatService.createCandidat(candidatDTO);
        return new ResponseEntity<>(aCandidatDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CandidatDTO> updateCandidat(CandidatDTO candidatDTO) throws Exception {
        log.debug("REST request to update the CandidatDTO object : {} ", candidatDTO);
        CandidatDTO aCandidatDTO = candidatService.updateCandidat(candidatDTO);
        return new ResponseEntity<>(aCandidatDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<CandidatDTO>> findAllCandidats() {
        log.debug("findCandidatDTOAlls() - REST request to get ALL CandidatDTOs ");
        List<CandidatDTO> aCandidatDTOS = candidatService.findAllCandidats();
        return new ResponseEntity<>(aCandidatDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CandidatDTO> findCandidatById(Long id) {
        log.debug("findCandidatDTOById() - REST request to get CandidatDTO with id: {}", id);
        CandidatDTO aCandidatDTO = candidatService.findCandidatById(id);
        return new ResponseEntity<>(aCandidatDTO, HttpStatus.OK);
    }

    @Override
    public void deleteCandidat(Long id) {
        log.debug("deleteCandidatDTO() - REST request to delete CandidatDTO with id: {}", id);
        candidatService.deleteCandidat(id);
    }

/*    @Override
    public ResponseEntity<Page<CandidatDTO>> findAllCandidatsPageable(Pageable pageable) {

        try {
            Page<CandidatDTO> aCandidatDTO = candidatService.findAllCandidatsPageable(pageable);
            return ResponseEntity.ok(aCandidatDTO);
        } catch (Exception e) {
            log.error("Error occurred while fetching paginated candidates", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }*/

    @Override
    public ResponseEntity<Page<CandidatDTO>> findAllCandidatsPageable(Pageable pageable) {
        log.debug("findFactureDTOById() - REST request to get FactureDTO with id: {}");
        Page<CandidatDTO> aCandidatDTO = candidatService.findAllCandidatsPageable(pageable);
        return new ResponseEntity<>(aCandidatDTO, HttpStatus.OK);
    }


}
