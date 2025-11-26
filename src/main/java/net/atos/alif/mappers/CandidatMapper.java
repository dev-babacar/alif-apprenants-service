package net.atos.alif.mappers;

import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.dto.LangueCandidatDTO;
import net.atos.alif.entities.CandidatEntity;
import net.atos.alif.entities.LangueCandidatEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

/**
 * A interface that CandidatMapper
 */
@Mapper(componentModel = "spring", uses = LangueCandidatMapper.class)
public interface CandidatMapper {

	/**
	 * Convert a CandidatDTO object to a CandidatEntity one
 	 */
	//@Mapping(target = "langueCandidatList", source = "langueCandidatList")
	CandidatEntity toEntity(CandidatDTO candidatDTO);

	/**
	 * Convert a CandidatEntity object to a CandidatDTO one
 	 */
	//@Mapping(target = "langueCandidatList", source = "langueCandidatList")
    CandidatDTO fromEntity(CandidatEntity candidatEntity);

	List<LangueCandidatEntity> toEntityList(List<LangueCandidatDTO> dtos);

	List<LangueCandidatDTO> toDTOList(List<LangueCandidatEntity> entities);

}
