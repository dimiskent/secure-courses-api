package be.skenteridis.courses.service;

import be.skenteridis.courses.dto.LoginRequestDTO;
import be.skenteridis.courses.dto.LoginResponseDTO;
import be.skenteridis.courses.dto.RegisterRequestDTO;
import be.skenteridis.courses.exception.EmailAlreadyExistsException;
import be.skenteridis.courses.exception.InvalidCredentialsException;
import be.skenteridis.courses.mapper.UserMapper;
import be.skenteridis.courses.model.User;
import be.skenteridis.courses.repository.UserRepository;
import be.skenteridis.courses.security.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;
    private final JwtUtils jwtUtils;
    private final BCryptPasswordEncoder encoder;
    public UserService(UserRepository repository, JwtUtils jwtUtils, BCryptPasswordEncoder encoder) {
        this.repository = repository;
        this.jwtUtils = jwtUtils;
        this.encoder = encoder;
        mapper = new UserMapper();
    }

    public void register(RegisterRequestDTO dto) {
        if(repository.existsByEmail(dto.getEmail()))
            throw new EmailAlreadyExistsException("Email already exists!");
        repository.save(mapper.toUser(dto, encoder.encode(dto.getPassword())));
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        User user = repository.findByEmail(dto.getEmail());
        if(user == null || !encoder.matches(dto.getPassword(), user.getPassword()))
            throw new InvalidCredentialsException("Given credentials are invalid!");
        return mapper.toDTO(
                jwtUtils.generate(
                        dto.getEmail(), Map.of("userId", user.getId(), "role", user.getRole().name())
                ),
                user.getName()
                );
    }
}
