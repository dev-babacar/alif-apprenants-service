/*package net.atos.alif.services.impl;

import net.atos.alif.dto.ApprenantDTO;
import net.atos.alif.entities.Apprenant;
import net.atos.alif.entities.Langue;
import net.atos.alif.mappers.CandidatMapper;
import net.atos.alif.repository.CandidatRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

import static net.atos.alif.enums.NumeroWatshap.TELEPHONE_PRINCIPAL;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;



/**
 *  Classe de test pour la classe ApprenantServiceImpl
 *
 * On indique à JUnit que cette classe est une classe de test
 * et que l'on souhaite utiliser l'extension MockitoExtension

@ExtendWith(MockitoExtension.class)
class ApprenantServiceImplTest {

    /**
     * On crée un objet ApprenantServiceImpl et on l'injecte dans les tests

    @Mock
    private CandidatRepository apprenantRepository;

    /**
     * On crée un objet ApprenantMapper et on l'injecte dans les tests

    @Mock
    private CandidatMapper apprenantMapper;

    /**
     * On crée un objet ApprenantServiceImpl et on l'injecte dans les tests

    @InjectMocks
    private CandidatServiceImpl apprenantService;

    /**
     * On crée un objet ApprenantDTO et on l'injecte dans les tests

    private ApprenantDTO mockApprenantDTO;




    /**
     * Test de la méthode createApprenant()
    @Test
    @DisplayName("Test de la méthode createApprenant() - succès")
    void testCreateApprenant_success() {
        /**
         * On crée un objet ApprenantDTO et un objet Apprenant

        ApprenantDTO apprenantDTO = new ApprenantDTO();
        Apprenant apprenant = new Apprenant();

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenant

        when(apprenantRepository.save(any())).thenReturn(apprenant);
        when(apprenantMapper.toEntity(apprenantDTO)).thenReturn(apprenant);
        when(apprenantMapper.fromEntity(apprenant)).thenReturn(apprenantDTO);

        /**
         * Ensuite, on appelle la méthode createApprenant()

        ApprenantDTO createdApprenantDTO = apprenantService.createApprenant(apprenantDTO);

        /**
         * On vérifie que l'objet retourné n'est pas null
         * et on vérifie que les méthodes ont été appelées le nombre de fois attendu

        assertNotNull(createdApprenantDTO);
        verify(apprenantRepository, times(1)).save(any());
        verify(apprenantMapper, times(1)).toEntity(apprenantDTO);
        verify(apprenantMapper, times(1)).fromEntity(apprenant);
    }


    @Test
    @DisplayName("Test de la méthode createApprenant() - échec")
    void testCreateApprenantFailure() {
        /**
         * On appelle la méthode createApprenant() avec un objet ApprenantDTO null

        ApprenantDTO createdApprenantDTO = apprenantService.createApprenant(null);

        /**
         * on verifie que l'objet retourné est null
         * et que les méthodes ne sont pas appelées puisque l'argument est null
         * et que la methode doit effectuer aucune operation

        assertNull(createdApprenantDTO);
        verify(apprenantRepository, times(0)).save(any(Apprenant.class));
        verify(apprenantMapper, times(0)).toEntity(any(ApprenantDTO.class));
        verify(apprenantMapper, times(0)).fromEntity(any(Apprenant.class));
    }


    @Test
    @DisplayName("Test de la méthode createApprenant() - apprenant prospect")
    void testCreateApprenantProspect() {
        /**
         * On crée un objet ApprenantDTO et crée un scenario ou l'apprenant est un prospect

        ApprenantDTO apprenantDTO = new ApprenantDTO();
        when(apprenantRepository
                .save(any(Apprenant.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        /**
         * On crée un objet Apprenant et on lui attribue un id, un nom, un prenom et un type

        Apprenant createdApprenant = new Apprenant();
        createdApprenant.setId(1L);
        createdApprenant.setNom("Djalo");
        createdApprenant.setPrenom("Nelson");
        createdApprenant.setTypeApprenant(TypeApprenant.PROSPECT);

        /**
         * Lorque l'une de ces méthodes est appelée, elle retourne l'objet createdApprenantt

        when(apprenantMapper.toEntity(apprenantDTO)).thenReturn(createdApprenant);
        when(apprenantMapper.fromEntity(createdApprenant)).thenReturn(apprenantDTO);

        /**
         * On appelle la méthode createApprenant()
         * et on vérifie que l'objet retourné n'est pas null
         * et correspond à l'objet createdApprenant

        apprenantService.createApprenant(apprenantDTO);
        verify(apprenantRepository, times(1)).save(any(Apprenant.class));
    }

    /**
     * Test de la méthode findApprenantById()


    @Test
    @DisplayName("Test de la méthode findApprenantById() - succès")
    void testFindApprenantByIdSuccess() {
        /**
         * On crée un objet Apprenant et un objet ApprenantDTO
        Apprenant apprenant = new Apprenant();
        apprenant.setId(1L);
        ApprenantDTO apprenantDTO = new ApprenantDTO();
        apprenantDTO.setId(1L);

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenant

        when(apprenantRepository.findById(anyLong())).thenReturn(Optional.of(apprenant));
        when(apprenantMapper.fromEntity(apprenant)).thenReturn(apprenantDTO);

        /**
         * On appelle la méthode findApprenantById()
         * et on vérifie que l'objet retourné n'est pas null
         * et correspond à l'objet apprenantDTO

        ApprenantDTO apprenants = apprenantService.findApprenantById(1L);
        Assertions.assertEquals(apprenantDTO, apprenants);
    }

    @Test
    @DisplayName("Test de la méthode findApprenantById() - échec avec id null")
    void testFindApprenantId_WithNullId() {
        /**
         * On appelle la méthode findApprenantById() avec un id null

        Long id = null;
        ApprenantDTO apprenantsDTO = apprenantService.findApprenantById(id);


        /**
         * On vérifie que l'objet retourné est null
         * Et que les méthodes ne sont pas appelées puisque l'argument est null
         * Et que la methode doit effectuer aucune operation

        assertNull(apprenantsDTO);
        verify(apprenantRepository, never()).findById(id);
        verify(apprenantMapper, never()).fromEntity(any(Apprenant.class));
    }

    /**
     * Test de la méthode findAll()


    @Test
    @DisplayName("Test de la méthode findAll() - succès")
    void testFindAllSuccess() {
        /**
         * On crée une liste d'objets Apprenant et une liste d'objets ApprenantDTO

        List<Apprenant> apprenantList = new ArrayList<>();
        Apprenant apprenant = new Apprenant();
        apprenant.setId(1L);
        apprenantList.add(apprenant);


        List<ApprenantDTO> apprenantListDTOS = new ArrayList<>();
        ApprenantDTO apprenantDTO= new ApprenantDTO();
        apprenantDTO.setId(1L);
        apprenantListDTOS.add(apprenantDTO);

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenantList

        when(apprenantRepository.findAll()).thenReturn(apprenantList);
        when(apprenantMapper.fromEntity(apprenant)).thenReturn(apprenantDTO);

        /**
         * On appelle la méthode findAll()
         * On vérifie que l'objet retourné n'est pas null et correspond à l'objet apprenantListDTOS

        List<ApprenantDTO> apprenantsDTO = apprenantService.findAll();
        Assertions.assertEquals(apprenantListDTOS, apprenantsDTO);
    }

    @Test
    @DisplayName("Test de la méthode findAll() - échec avec liste vide")
    void testFindAllwithEmptyResult() {
        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne une liste vide

        when(apprenantRepository.findAll()).thenReturn(Collections.emptyList());

        /**
         * On appelle la méthode findAll()
         * On vérifie que l'objet retourné est vide

        List<ApprenantDTO> apprenantsDTO = apprenantService.findAll();
        Assertions.assertEquals(Collections.emptyList(), apprenantsDTO);

        /**
         * On vérifie que la condition donnée est vraie
         * Et que la méthode findAll() est appelée une fois

        assertTrue(apprenantsDTO.isEmpty());
        verify(apprenantRepository, times(1)).findAll();

    }

    /**
     * Test de la méthode deleteApprenantById()


    @Test
    @DisplayName("Test de la méthode deleteApprenantById() - succès")
    void testDeleteApprnantSuccess() {
        /**
         * On crée un objet Apprenant et ApprenantDTO

        Long id = 1L;
        Apprenant apprenant = new Apprenant();
        apprenant.setId(id);
        ApprenantDTO apprenantDTO =  new ApprenantDTO();
        apprenantDTO.setId(id);

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenant

        when(apprenantRepository.findById(anyLong())).thenReturn(Optional.of(apprenant));
        when(apprenantMapper.fromEntity(apprenant)).thenReturn(apprenantDTO);

        /**
         * On appelle la méthode deleteApprenantById()
         * Et que la méthode deleteById() est appelée une fois

        apprenantService.deleteApprenantById(id);
        verify(apprenantRepository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName("Test de la méthode deleteApprenantById() - échec avec id null")
    void testDeleteApprenantByIdWithIdNull() {
        Long id = null;

        /**
         * On appelle la méthode deleteApprenantById() avec un id null
         * Et que la méthode deleteById() n'est pas appelée

        apprenantService.deleteApprenantById(id);
        verify(apprenantRepository, never()).deleteById(id);
    }

    /**
     * Test de la méthode updateApprenant()


    @Test
    @DisplayName("Test de la méthode updateApprenant() - succès")
    void testUpdateApprenantSuccess() {
        /**
         * On crée un objet Apprenant et ApprenantDTO

        Long id = 1L;
        Apprenant apprenant = new Apprenant();
        apprenant.setId(id);
        ApprenantDTO apprenantDTO =  new ApprenantDTO();
        apprenantDTO.setId(id);

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenant

        when(apprenantRepository.findById(apprenantDTO.getId())).thenReturn(Optional.of(apprenant));
        when(apprenantMapper.toEntity(apprenantDTO)).thenReturn(apprenant);
        when(apprenantRepository.save(apprenant)).thenReturn(apprenant);
        when(apprenantMapper.fromEntity(apprenant)).thenReturn(apprenantDTO);

        /**
         * On appelle la méthode updateApprenant()
         * Puis on fait une vérification que l'objet retourné n'est pas null et correspond à l'objet apprenantDTO
         * Et que la méthode save() est appelée une fois

        ApprenantDTO updateApprenantDTO = apprenantService.updateApprenant(apprenantDTO);

        assertNotNull(updateApprenantDTO);
        assertEquals(apprenantDTO, updateApprenantDTO);
        verify(apprenantRepository, times(1)).save(apprenant);

    }

    /**
     * Test pour la méthode updateComptence()


    @Test
    @DisplayName("Test de la méthode updateApprenantCompetences() - succès")
    void testUpdateApprenantComptences_Sucess() {
        /**
         * On crée un objet Apprenant et ApprenantDTO

        Long id = 1L;
        Apprenant apprenant = new Apprenant();
        apprenant.setId(id);
        ApprenantDTO apprenantDTO =  new ApprenantDTO();
        apprenantDTO.setId(id);

        /**
         * Lorsque l'une de ces méthodes est appelée, elle retourne l'objet apprenant
         * puis on appelle la méthode updateApprenantCompetences()

        when(apprenantRepository.findById(apprenantDTO.getId())).thenReturn(Optional.of(apprenant));
        when(apprenantMapper.toEntity(apprenantDTO)).thenReturn(apprenant);
        when(apprenantRepository.save(apprenant)).thenReturn(apprenant);
        when(apprenantMapper.fromEntity(apprenant)).thenReturn(apprenantDTO);

        ApprenantDTO result = apprenantService.updateApprenantCompetences(id, apprenantDTO);

        /**
         *  Vérification que l'objet retourné n'est pas null et correspond à l'objet apprenantDTO
         *  Et que la méthode save() est appelée une fois

        assertNotNull(result);
        assertEquals(apprenantDTO, result);

        verify(apprenantRepository, times(1)).save(apprenant);
    }


    /**
     * Test de la méthode updateApprenantById()

    @Test
    @DisplayName("Test de la méthode updateApprenantById() - succès")
    void testUpdateApprenantById() {
        Long id = null;

        /**
         * On appelle la méthode updateApprenantById() avec un id null
         * Et on vérifie que la méthode save() n'est pas appelée

        apprenantService.updateApprenantById(id, null);
        verify(apprenantRepository, never()).save(any(Apprenant.class));
    }

    /**
     * Test de la méthode hasContactField()


    @Test
    @DisplayName("Test de la méthode hasContactField() - succès quand les champs sont remplis")
    void testHasContactFieldReturnsTrueWhenOk() {
        /**
         * On cree un mock de ApprenantDTO
         * On lui dit de retourner une chaine de caractère pour le champ telephone lorsqu'on appelle la méthode getTelephone()
         * On appelle la méthode hasContactField() et on vérifie que le résultat est vrai

        mockApprenantDTO = mock(ApprenantDTO.class);
        when(mockApprenantDTO.getTelephone()).thenReturn("771234567");

        assertTrue(apprenantService.hasContactField(mockApprenantDTO));
    }

    @Test
    @DisplayName("Test de la méthode hasContactField() - échec quand les champs sont vides")
    void testHasContactFieldReturnsFalseWhenFieldsIsEmpty() {
        /**
         * On cree un mock de ApprenantDTO
         * On lui dit de retourner une chaine vide pour les champs telephone et telephoneSecondaire et email et emailSecondaire
         * lorsqu'on appelle les méthodes getTelephone(), getTelephoneSecondaire(), getEmail() et getEmailSecondaire()
         * On appelle la méthode hasContactField() et on vérifie que le résultat est faux

        mockApprenantDTO = mock(ApprenantDTO.class);
        when(mockApprenantDTO.getTelephone()).thenReturn("");
        when(mockApprenantDTO.getTelephoneSecondaire()).thenReturn("");
        when(mockApprenantDTO.getEmail()).thenReturn("");
        when(mockApprenantDTO.getEmailSecondaire()).thenReturn("");

        assertFalse(apprenantService.hasContactField(mockApprenantDTO));
    }

    @Test
    @DisplayName("Test de la méthode hasContactField() - échec quand un champ est null")
    public void testHasContactFieldReturnsFalseIfOneFieldIsNull() {
        /**
         * On cree un mock de ApprenantDTO
         * On lui dit de retourner null pour le champ telephone et une chaine vide pour les champs telephoneSecondaire et email et emailSecondaire
         * lorsqu'on appelle les méthodes getTelephone(), getTelephoneSecondaire(), getEmail() et getEmailSecondaire()
         * On appelle la méthode hasContactField() et on vérifie que le résultat est faux

        mockApprenantDTO = mock(ApprenantDTO.class);
        when(mockApprenantDTO.getTelephone()).thenReturn(null);
        when(mockApprenantDTO.getTelephoneSecondaire()).thenReturn("");
        when(mockApprenantDTO.getEmail()).thenReturn("");
        when(mockApprenantDTO.getEmailSecondaire()).thenReturn("");

        assertFalse(apprenantService.hasContactField(mockApprenantDTO));
    }

    /**
     * Test de la méthode hasAllRequiredFields()


    @Test
    @DisplayName("Test de la méthode hasAllRequiredFields() - succès quand les champs sont remplis")
    void testHasAllRequiredFieldsReturnsTrueWhenOk() {
        /**
         * On crée un objet ApprenantDTO
         * On lui donne des valeurs pour les champs nom, prenom, telephone, numeroWatshap, matricule et dateNaissance
         * On appelle la méthode hasAllRequiredFields() et on vérifie que le résultat est vrai


        ApprenantDTO apprenantDTO = new ApprenantDTO();
        apprenantDTO.setNom("Test");
        apprenantDTO.setPrenom("User");
        apprenantDTO.setTelephone("1234567890");
        apprenantDTO.setNumeroWatshap(TELEPHONE_PRINCIPAL);
        apprenantDTO.setMatricule(BigDecimal.valueOf(1234567890));
        apprenantDTO.setDateNaissance(Date.from(Instant.now()));

        boolean result = apprenantService.hasAllRequiredFields(apprenantDTO);

        Assertions.assertTrue(result);
    }

    @Test
    @DisplayName("Test de la méthode hasAllRequiredFields() - échec quand un champ est vide")
    void testHasAllRequiredFieldsReturnsFalseWhenOneFieldIsEmpty() {

         * On crée un objet ApprenantDTO
         * On lui donne une valeur vide pour le champ nom et des valeurs pour les champs prenom, telephone, numeroWatshap, matricule et dateNaissance
         * On appelle la méthode hasAllRequiredFields() et on vérifie que le résultat est faux


        ApprenantDTO apprenantDTO = new ApprenantDTO();
        apprenantDTO.setNom("");
        apprenantDTO.setPrenom("User");
        apprenantDTO.setTelephone("1234567890");
        apprenantDTO.setNumeroWatshap(TELEPHONE_PRINCIPAL);
        apprenantDTO.setMatricule(BigDecimal.valueOf(1234567890));
        apprenantDTO.setDateNaissance(Date.from(Instant.now()));

        boolean result = apprenantService.hasAllRequiredFields(apprenantDTO);

        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Test de la méthode hasAllRequiredFields() - échec quand un champ est null")
    void testHasAllRequiredFieldsReturnsFalseWhenOneFieldIsNull() {

         * On crée un objet ApprenantDTO
         * On lui donne une valeur null pour le champ nom et des valeurs pour les champs prenom, telephone, numeroWatshap, matricule et dateNaissance
         * On appelle la méthode hasAllRequiredFields() et on vérifie que le résultat est faux


        ApprenantDTO apprenantDTO = new ApprenantDTO();
        apprenantDTO.setNom(null);
        apprenantDTO.setPrenom("User");
        apprenantDTO.setTelephone("1234567890");
        apprenantDTO.setNumeroWatshap(TELEPHONE_PRINCIPAL);
        apprenantDTO.setMatricule(BigDecimal.valueOf(1234567890));
        apprenantDTO.setDateNaissance(Date.from(Instant.now()));

        boolean result = apprenantService.hasAllRequiredFields(apprenantDTO);

        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Test de la méthode hasAllRequiredFields() - échec quand tous les champs sont vides")
    void hasAllRequiredFields_shouldReturnFalse_whenAllFieldsIsEmpty() {
        /**
         * On crée un objet ApprenantDTO vide
         * On crée un objet ApprenantServiceImpl
         * On appelle la méthode hasAllRequiredFields() et on vérifie que le résultat est faux


        ApprenantDTO apprenantDTO = new ApprenantDTO();

        CandidatServiceImpl service = new CandidatServiceImpl();

        boolean result = service.hasAllRequiredFields(apprenantDTO);

        assertFalse(result);
    }

    @Test
    @DisplayName("Test de la méthode enrichirCompetences() - succès lorsqu'on met à jour les champs")
    void testEnrichCompetences() {

         * On creer un objet de type old et new ApprenantDTO
         * On lui donne des valeurs pour les champs
         * On creer une liste de langues
         * On ajoute les langues à la liste

        ApprenantDTO oldapprenantDTO = new ApprenantDTO();
        oldapprenantDTO.setDureEtude("2 ans");
        oldapprenantDTO.setEtablissementIslamiqueFrequente("Ecole Française");
        oldapprenantDTO.setProfession("Etudiant");

        List<Langue> oldslangues = new ArrayList<>();
        Langue oldlangue1 = new Langue();
        Langue oldlangue2 = new Langue();
        oldlangue1.setLibelle("Français");
        oldlangue2.setLibelle("Anglais");
        oldapprenantDTO.setLangues(oldslangues);

        ApprenantDTO newapprenantDTO = new ApprenantDTO();
        newapprenantDTO.setDureEtude("3 ans");
        newapprenantDTO.setEtablissementIslamiqueFrequente("Ecole Islamique");
        newapprenantDTO.setProfession("Mecanicien");


        List<Langue> newLangues = new ArrayList<>();
        Langue newLangue1 = new Langue();
        Langue newLangue2   = new Langue();
        newLangue1.setLibelle("Arabe");
        newLangue2.setLibelle("Wolof");
        newLangues.add(newLangue1);
        newLangues.add(newLangue2);
        newapprenantDTO.setLangues(newLangues);


         * On appelle la méthode enrichirCompetences() et on vérifie que les champs sont bien mis à jour

        ApprenantDTO resultDTO = apprenantService.enrichCompetences(oldapprenantDTO, newapprenantDTO);

        /**
         * On vérifie que les champs sont bien mis à jour
         * Et que les valeurs attendues dans resultDTO sont bien celles dans newapprenantDTO

        assertEquals(newapprenantDTO.getDureEtude(), resultDTO.getDureEtude());
        assertEquals(newapprenantDTO.getEtablissementIslamiqueFrequente(), resultDTO.getEtablissementIslamiqueFrequente());
        assertEquals(newapprenantDTO.getProfession(), resultDTO.getProfession());
        assertEquals(newLangues.size(), resultDTO.getLangues().size());
        assertEquals(newLangues.get(0), resultDTO.getLangues().get(0));
        assertEquals(newLangues.get(1), resultDTO.getLangues().get(1));

    }

}*/
