package in.ankit.mapper;


import org.mapstruct.Mapper;

import in.ankit.dto.UserDTO;
import in.ankit.models.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(UserDTO userDTO);
}
