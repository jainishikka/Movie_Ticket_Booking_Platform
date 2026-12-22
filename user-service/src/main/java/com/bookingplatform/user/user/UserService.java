package com.bookingplatform.user.user;

import com.bookingplatform.user.common.EmailAlreadyExistsException;
import com.bookingplatform.user.role.Role;
import com.bookingplatform.user.role.RoleName;
import com.bookingplatform.user.role.RoleRepository;
import com.bookingplatform.user.user.dto.RegisterRequest;
import com.bookingplatform.user.user.dto.UserResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.roleRepository=roleRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest req){
        String email=req.email().trim().toLowerCase();

        if(userRepository.existsByEmailIgnoreCase(email)){
            throw new EmailAlreadyExistsException();
        }

        Role userRole = roleRepository.findByName(RoleName.USER)
                .orElseThrow(() -> new IllegalStateException("USER role missing, check the V1 migration"));

        User user=new User();
        user.setName(req.name().trim());
        user.setEmail(req.email());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setPhone(req.phone());
        user.getRoles().add(userRole);

        try{
            userRepository.saveAndFlush(user);
        }catch (DataIntegrityViolationException e){
            // two requests registered the same email at the same moment
            throw new EmailAlreadyExistsException();
        }

        return toResponse(user);
    }

    static UserResponse toResponse(User u) {
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getPhone(),
                u.getRoles().stream().map(r -> r.getName().name()).collect(Collectors.toSet()));
    }
}
