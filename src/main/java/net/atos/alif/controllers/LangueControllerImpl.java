package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.LangueController;
import net.atos.alif.dto.LangueDTO;
import net.atos.alif.services.LangueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class LangueControllerImpl implements LangueController {

    private final LangueService langueService;

    @Override
    public ResponseEntity<LangueDTO> createLangue(LangueDTO langueDTO) throws Exception {
        log.debug("REST request to create a LangueDTO object : {} ", langueDTO);
        LangueDTO aLangueDTO = langueService.createLangue(langueDTO);
        return new ResponseEntity<>(aLangueDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<LangueDTO> updateLangue(LangueDTO langueDTO) throws Exception {
        log.debug("REST request to update the LangueDTO object : {} ", langueDTO);
        LangueDTO aLangueDTO = langueService.updateLangue(langueDTO);
        return new ResponseEntity<>(aLangueDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<LangueDTO>> findAllLangues() {
        log.debug("findLangueDTOAlls() - REST request to get ALL LangueDTOs ");
        List<LangueDTO> aLangueDTOS = langueService.findAllLangues();
        return new ResponseEntity<>(aLangueDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<LangueDTO> findLangueById(Long id) {
        log.debug("findLangueDTOById() - REST request to get LangueDTO with id: {}", id);
        LangueDTO aLangueDTO = langueService.findLangueById(id);
        return new ResponseEntity<>(aLangueDTO, HttpStatus.OK);
    }

    @Override
    public void deleteLangue(Long id) {
        log.debug("deleteLangueDTO() - REST request to delete LangueDTO with id: {}", id);
        langueService.deleteLangue(id);
    }
}
