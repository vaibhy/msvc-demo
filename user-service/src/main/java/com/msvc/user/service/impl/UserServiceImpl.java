package com.msvc.user.service.impl;

import com.msvc.user.dto.UserDTO;
import com.msvc.user.entity.User;
import com.msvc.user.mappers.UserMapper;
import com.msvc.user.repository.UserRepository;
import com.msvc.user.service.UserService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // required args constructor not use then need to use this
//    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
//        this.userRepository = userRepository;
//        this.userMapper = userMapper;
//    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        // Convert DTO → Entity
        User user = userMapper.toEntity(userDTO);
        // Save entity in DB
        User savedUser = userRepository.save(user);
        // Convert Entity → DTO
        return userMapper.toDto(savedUser);
    }

    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElse(null);
    }

// without mapper

//            return userRepository.findAll()
//                    .stream()
//                .map(this::mapToDTO)
//                .collect(Collectors.toList());

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }


//    private UserDTO mapToDTO(User user) {
//        return UserDTO.builder()
//                .id(user.getId())
//                .name(user.getName())
//                .email(user.getEmail())
//                .build();`
//    }
}
