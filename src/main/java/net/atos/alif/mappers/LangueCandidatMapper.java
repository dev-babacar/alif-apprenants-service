package net.atos.alif.mappers;

import net.atos.alif.dto.LangueCandidatDTO;
import net.atos.alif.entities.LangueCandidatEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * A interface that LangueCandidatMapper
 */
@Mapper(componentModel = "spring")
public interface LangueCandidatMapper {

	/**
	 * Convert a LangueCandidatDTO object to a LangueCandidatEntity one
 	 */
	@Mappings({
			@Mapping(target = "langueEntity.id", source = "langueId"),
			@Mapping(target = "candidatEntity.personneId", source = "candidatId")  // Associer candidatId à personneId
	})
    LangueCandidatEntity toEntity(LangueCandidatDTO langueCandidatDTO);

	/**
	 * Convert a LangueCandidatEntity object to a LangueCandidatDTO one
 	 */
	@Mappings({
			@Mapping(target = "langueId", source = "langueCandidatEntity.id"),
			@Mapping(target = "candidatId", source = "candidatEntity.personneId")  // Si `personneId` est l'ID du candidat
	})
    LangueCandidatDTO fromEntity(LangueCandidatEntity langueCandidatEntity);

}
