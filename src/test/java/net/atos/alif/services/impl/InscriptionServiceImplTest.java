/*package net.atos.alif.services.impl;

import net.atos.alif.dto.InscriptionDTO;
import net.atos.alif.entities.Inscription;
import net.atos.alif.mappers.InscriptionMapper;
import net.atos.alif.repository.InscriptionRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InscriptionServiceImplTest {

    @Mock
    private InscriptionRepository inscriptionRepository;
    @Mock
    private InscriptionMapper inscriptionMapper;
    @InjectMocks
    private InscriptionServiceImpl inscriptionService;
    private InscriptionDTO inscriptionDTO;

    @Test
    @DisplayName("Test createInscription - success")
    void testCreateInscription_success() {
        /**
         * On crée un objet InscriptionDTO et un objet Inscription

        InscriptionDTO inscriptionDTO = new InscriptionDTO();
        Inscription inscription = new Inscription();

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenant

        when(inscriptionRepository.save(any())).thenReturn(inscription);
        when(inscriptionMapper.toEntity(inscriptionDTO)).thenReturn(inscription);
        when(inscriptionMapper.fromEntity(inscription)).thenReturn(inscriptionDTO);

        /**
         * Ensuite, on appelle la méthode createApprenant()

        InscriptionDTO createdInscriptionDTO = inscriptionService.createInscription(inscriptionDTO);

        /**
         * On vérifie que l'objet retourné n'est pas null
         * et on vérifie que les méthodes ont été appelées le nombre de fois attendu

        assertNotNull(createdInscriptionDTO);
        verify(inscriptionRepository, times(1)).save(any());
        verify(inscriptionMapper, times(1)).toEntity(inscriptionDTO);
        verify(inscriptionMapper, times(1)).fromEntity(inscription);
    }


    @Test
    @DisplayName("Test createInscription when InscriptionDTO is null")
    void testCreateInscriptionFailure() {
        /**
         * On appelle la méthode createInscription() avec un objet InscriptionDTO null

        InscriptionDTO createdInscriptionDTO = inscriptionService.createInscription(null);

        /**
         * on verifie que l'objet retourné est null
         * et que les méthodes ne sont pas appelées puisque l'argument est null
         * et que la methode doit effectuer aucune operation

        assertNull(createdInscriptionDTO);
        verify(inscriptionRepository, times(0)).save(any(Inscription.class));
        verify(inscriptionMapper, times(0)).toEntity(any(InscriptionDTO.class));
        verify(inscriptionMapper, times(0)).fromEntity(any(Inscription.class));
    }


    @Test
    @DisplayName("Test createApprenant with only contact field set")
    void testCreateInscriptionProspect() {
        /**
         * On crée un objet ApprenantDTO et crée un scenario ou l'apprenant est un prospect

        InscriptionDTO inscriptionDTO = new InscriptionDTO();
        when(inscriptionRepository
                .save(any(Inscription.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        /**
         * On crée un objet Apprenant et on lui attribue un id, un nom, un prenom et un type

        Inscription createdInscription = new Inscription();
                createdInscription.setId(1L);
        createdInscription.setDescription("Inscript1");
        createdInscription.setActive(true);

        /**
         * Lorque l'une de ces méthodes est appelée, elle retourne l'objet createdInscription

        when(inscriptionMapper.toEntity(inscriptionDTO)).thenReturn(createdInscription);
        when(inscriptionMapper.fromEntity(createdInscription)).thenReturn(inscriptionDTO);

        /**
         * On appelle la méthode createdInscription()
         * et on vérifie que l'objet retourné n'est pas null
         * et correspond à l'objet createdInscription

        inscriptionService.createInscription(inscriptionDTO);
        verify(inscriptionRepository, times(1)).save(any(Inscription.class));
    }

}*/