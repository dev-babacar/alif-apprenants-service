package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.InscriptionClasseController;
import net.atos.alif.dto.CandidatRejeteDTO;
import net.atos.alif.dto.InscriptionClasseDTO;
import net.atos.alif.services.InscriptionClasseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class InscriptionClasseControllerImpl implements InscriptionClasseController {

    private final InscriptionClasseService inscriptionClasseService;

    @Override
    public ResponseEntity<InscriptionClasseDTO> createInscriptionClasse(InscriptionClasseDTO inscriptionClasseDTO) throws Exception {
        log.debug("REST request to create a InscriptionClasseDTO object : {} ", inscriptionClasseDTO);
        InscriptionClasseDTO aInscriptionClasseDTO = inscriptionClasseService.createInscriptionClasse(inscriptionClasseDTO);
        return new ResponseEntity<>(aInscriptionClasseDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<InscriptionClasseDTO> updateInscriptionClasse(InscriptionClasseDTO inscriptionClasseDTO) throws Exception {
        log.debug("REST request to update the InscriptionClasseDTO object : {} ", inscriptionClasseDTO);
        InscriptionClasseDTO aInscriptionClasseDTO = inscriptionClasseService.updateInscriptionClasse(inscriptionClasseDTO);
        return new ResponseEntity<>(aInscriptionClasseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<InscriptionClasseDTO>> findAllInscriptionClasses() {
        log.debug("findInscriptionClasseDTOAlls() - REST request to get ALL InscriptionClasseDTOs ");
        List<InscriptionClasseDTO> aInscriptionClasseDTOS = inscriptionClasseService.findAllInscriptionClasses();
        return new ResponseEntity<>(aInscriptionClasseDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<InscriptionClasseDTO> findInscriptionClasseById(Long id) {
        log.debug("findInscriptionClasseDTOById() - REST request to get InscriptionClasseDTO with id: {}", id);
        InscriptionClasseDTO aInscriptionClasseDTO = inscriptionClasseService.findInscriptionClasseById(id);
        return new ResponseEntity<>(aInscriptionClasseDTO, HttpStatus.OK);
    }

    @Override
    public void deleteInscriptionClasse(Long id) {
        log.debug("deleteInscriptionClasseDTO() - REST request to delete InscriptionClasseDTO with id: {}", id);
        inscriptionClasseService.deleteInscriptionClasse(id);
    }

    @Override
    public ResponseEntity<List<CandidatRejeteDTO>> getCandidatsRejetes() {
        log.debug("REST request to get all rejected candidates with details");
        try {
            List<CandidatRejeteDTO> candidatsRejetes = inscriptionClasseService.getCandidatsRejetes();

            if (candidatsRejetes.isEmpty()) {
                log.info("No rejected candidates found");
                return new ResponseEntity<>(candidatsRejetes, HttpStatus.NO_CONTENT);
            }

            log.info("Found {} rejected candidates", candidatsRejetes.size());
            return new ResponseEntity<>(candidatsRejetes, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Error while retrieving rejected candidates: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<List<CandidatRejeteDTO>> getCandidatsParStatut(String statut) {
        log.debug("REST request to get candidates with status: {}", statut);

        if (statut == null || statut.trim().isEmpty()) {
            log.warn("Status parameter is null or empty");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        try {
            // ✅ Normaliser le statut pour PostgreSQL (majuscules)
            String statutNormalise = statut.toUpperCase().trim();
            List<CandidatRejeteDTO> candidats = inscriptionClasseService.getCandidatsParStatut(statutNormalise);

            if (candidats.isEmpty()) {
                log.info("No candidates found with status: {}", statutNormalise);
                return new ResponseEntity<>(candidats, HttpStatus.NO_CONTENT);
            }

            log.info("Found {} candidates with status: {}", candidats.size(), statutNormalise);
            return new ResponseEntity<>(candidats, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Error while retrieving candidates with status {}: {}", statut, e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
