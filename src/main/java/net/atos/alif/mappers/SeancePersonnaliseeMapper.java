package net.atos.alif.mappers;

import net.atos.alif.dto.SeancePersonnaliseeDTO;
import net.atos.alif.entities.SeancePersonnaliseeEntity;
import org.mapstruct.Mapper;

/**
 * A interface that SeancePersonnaliseeMapper
 */
@Mapper(componentModel = "spring")
public interface SeancePersonnaliseeMapper {

	/**
	 * Convert a SeancePersonnaliseeDTO object to a SeancePersonnaliseeEntity one
 	 */
    SeancePersonnaliseeEntity toEntity(SeancePersonnaliseeDTO seancePersonnaliseeDTO);

	/**
	 * Convert a SeancePersonnaliseeEntity object to a SeancePersonnaliseeDTO one
 	 */
    SeancePersonnaliseeDTO fromEntity(SeancePersonnaliseeEntity seancePersonnaliseeEntity);

}
