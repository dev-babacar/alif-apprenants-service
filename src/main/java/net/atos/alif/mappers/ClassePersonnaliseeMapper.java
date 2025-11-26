package net.atos.alif.mappers;

import net.atos.alif.dto.ClassePersonnaliseeDTO;
import net.atos.alif.entities.ClassePersonnaliseeEntity;
import org.mapstruct.Mapper;

/**
 * A interface that ClassePersonnaliseeMapper
 */
@Mapper(componentModel = "spring")
public interface ClassePersonnaliseeMapper {

	/**
	 * Convert a ClassePersonnaliseeDTO object to a ClassePersonnaliseeEntity one
 	 */
    ClassePersonnaliseeEntity toEntity(ClassePersonnaliseeDTO classePersonnaliseeDTO);

	/**
	 * Convert a ClassePersonnaliseeEntity object to a ClassePersonnaliseeDTO one
 	 */
    ClassePersonnaliseeDTO fromEntity(ClassePersonnaliseeEntity classePersonnaliseeEntity);

}
