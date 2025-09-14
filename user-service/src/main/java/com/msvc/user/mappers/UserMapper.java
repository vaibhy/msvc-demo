package com.msvc.user.mappers;


import com.msvc.user.dto.UserDTO;
import com.msvc.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // old one
//    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
//    UserDto toDto(User user);
//    User toEntity(UserDto userDto);

    // new one with spring component model

    // help to convert entiy to dto
    UserDTO toDto(User user);

    //without mapstrcut
    // usedto obj
    // obj.set
    //return obj

    // help to convert dto to enttiy
    User toEntity(UserDTO userDto);


}
