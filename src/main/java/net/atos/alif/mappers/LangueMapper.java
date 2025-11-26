package net.atos.alif.mappers;

import net.atos.alif.dto.LangueDTO;
import net.atos.alif.entities.LangueEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * A interface that LangueMapper
 */
@Mapper(componentModel = "spring", uses = LangueCandidatMapper.class)
public interface LangueMapper {

	/**
	 * Convert a LangueDTO object to a LangueEntity one
 	 */
	@Mapping(target = "langueCandidatList", source = "langueCandidatList")
    LangueEntity toEntity(LangueDTO langueDTO);

	/**
	 * Convert a LangueEntity object to a LangueDTO one
 	 */
	@Mapping(target = "langueCandidatList", source = "langueCandidatList")
    LangueDTO fromEntity(LangueEntity langueEntity);

}
