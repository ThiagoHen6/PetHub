package com.example.pethub.service;

import com.example.pethub.dto.UserRequestDTO;
import com.example.pethub.dto.UserResponseDTO;
import com.example.pethub.mapper.UserMapper;
import com.example.pethub.model.User;
import com.example.pethub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if(user == null) {
            throw new UsernameNotFoundException("Usuário não encontrado: " + username);
        }
        return user;
     }

     public UserResponseDTO cadastrarUsuario(UserRequestDTO dto) {
         User user = userMapper.toEntity(dto);
         user.setPassword(passwordEncoder.encode(user.getPassword()));
         User userSalvo = userRepository.save(user);
         return userMapper.toResponse(userSalvo);
     }
}
