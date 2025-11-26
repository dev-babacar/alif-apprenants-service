package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.InscriptionController;
import net.atos.alif.dto.InscriptionDTO;
import net.atos.alif.services.InscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class InscriptionControllerImpl implements InscriptionController {

    private final InscriptionService inscriptionService;

    @Override
    public ResponseEntity<InscriptionDTO> createInscription(InscriptionDTO inscriptionDTO) throws Exception {
        log.debug("REST request to create a InscriptionDTO object : {} ", inscriptionDTO);
        InscriptionDTO aInscriptionDTO = inscriptionService.createInscription(inscriptionDTO);
        return new ResponseEntity<>(aInscriptionDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<InscriptionDTO> updateInscription(InscriptionDTO inscriptionDTO) throws Exception {
        log.debug("REST request to update the InscriptionDTO object : {} ", inscriptionDTO);
        InscriptionDTO aInscriptionDTO = inscriptionService.updateInscription(inscriptionDTO);
        return new ResponseEntity<>(aInscriptionDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<InscriptionDTO>> findAllInscriptions() {
        log.debug("findInscriptionDTOAlls() - REST request to get ALL InscriptionDTOs ");
        List<InscriptionDTO> aInscriptionDTOS = inscriptionService.findAllInscriptions();
        return new ResponseEntity<>(aInscriptionDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<InscriptionDTO> findInscriptionById(Long id) {
        log.debug("findInscriptionDTOById() - REST request to get InscriptionDTO with id: {}", id);
        InscriptionDTO aInscriptionDTO = inscriptionService.findInscriptionById(id);
        return new ResponseEntity<>(aInscriptionDTO, HttpStatus.OK);
    }

    @Override
    public void deleteInscription(Long id) {
        log.debug("deleteInscriptionDTO() - REST request to delete InscriptionDTO with id: {}", id);
        inscriptionService.deleteInscription(id);
    }
}
