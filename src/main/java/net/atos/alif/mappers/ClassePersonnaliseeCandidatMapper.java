package net.atos.alif.mappers;

import net.atos.alif.dto.ClassePersonnaliseeCandidatDTO;
import net.atos.alif.entities.ClassePersonnaliseeCandidatEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * A interface that ClassePersonnaliseeCandidatMapper
 */
@Mapper(componentModel = "spring")
public interface ClassePersonnaliseeCandidatMapper {

	/**
	 * Convert a ClassePersonnaliseeCandidatDTO object to a ClassePersonnaliseeCandidatEntity one
 	 */
	@Mapping(source = "classePersonnaliseeId", target = "classePersonnaliseeEntity.id")
	@Mapping(source = "candidatId", target = "candidatEntity.personneId")
    ClassePersonnaliseeCandidatEntity toEntity(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO);

	/**
	 * Convert a ClassePersonnaliseeCandidatEntity object to a ClassePersonnaliseeCandidatDTO one
 	 */
	@Mapping(source = "classePersonnaliseeEntity.id", target = "classePersonnaliseeId")
	@Mapping(source = "candidatEntity.personneId", target = "candidatId")
    ClassePersonnaliseeCandidatDTO fromEntity(ClassePersonnaliseeCandidatEntity classePersonnaliseeCandidatEntity);

}
