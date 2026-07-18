package com.archit.libraryhub.service;

import com.archit.libraryhub.dto.*;
import com.archit.libraryhub.entity.RefreshToken;
import com.archit.libraryhub.entity.User;
import com.archit.libraryhub.enums.Role;

import com.archit.libraryhub.exception.BadRequestException;
import com.archit.libraryhub.exception.DuplicateResourceException;
import com.archit.libraryhub.exception.ResourceNotFoundException;
import com.archit.libraryhub.exception.UnauthorizedException;
import com.archit.libraryhub.repository.BorrowRecordRepository;
import com.archit.libraryhub.repository.RefreshTokenRepository;
import com.archit.libraryhub.repository.UserRepository;
import com.archit.libraryhub.security.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final BorrowRecordRepository borrowRecordRepository;

    private final RefreshTokenRepository refreshTokenRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, BorrowRecordRepository borrowRecordRepository, RefreshTokenRepository refreshTokenRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.borrowRecordRepository = borrowRecordRepository;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    public void registerUser(UserRegistrationRequest request){

        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new DuplicateResourceException("Email already exists");
        }

        User user=new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.MEMBER);

        userRepository.save(user);

    }


    @Transactional
    public LoginResponse loginUser(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UnauthorizedException("Invalid email or password"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword()))
        {
            throw new UnauthorizedException("Invalid email or password");
        }
        String accessToken =
                jwtService.generateAccessToken(user.getEmail());

        String refreshToken =
                jwtService.generateRefreshToken(user.getEmail());

        refreshTokenRepository.deleteByUser(user);

        RefreshToken token = new RefreshToken();

        token.setToken(refreshToken);

        token.setUser(user);

        token.setExpiryDate(
                jwtService.getRefreshTokenExpiryDate()
        );

        refreshTokenRepository.save(token);

        return new LoginResponse(
                accessToken,
                refreshToken,
                "Bearer"
        );
    }

    public List<UserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        List<UserResponse> response = new ArrayList<>();

        for (User user : users) {

            response.add(mapToUserResponse(user));

        }

        return response;

    }

    private UserResponse mapToUserResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }

    public UpdateRoleResponse updateUserRole(Long id, UpdateRoleRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setRole(request.getRole());

        User savedUser = userRepository.save(user);

        UpdateRoleResponse response = new UpdateRoleResponse();

        response.setMessage("Role updated successfully");
        response.setUserId(savedUser.getId());
        response.setRole(savedUser.getRole());

        return response;

    }

    public DeletedUserResponse deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (borrowRecordRepository.existsByUserAndReturnedFalse(user)) {
            throw new BadRequestException(
                    "Cannot delete user with active borrowed books"
            );
        }

        DeletedUserResponse response = new DeletedUserResponse();

        response.setMessage("User deleted successfully");
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        refreshTokenRepository.deleteByUser(user);

        userRepository.delete(user);

        return response;

    }

    public RefreshTokenResponse refreshAccessToken(RefreshTokenRequest request){

        RefreshToken refreshToken = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() ->
                        new UnauthorizedException("Invalid refresh token"));

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {

            refreshTokenRepository.delete(refreshToken);

            throw new UnauthorizedException("Refresh token has expired");
        }

        if (!jwtService.isTokenValid(
                request.getRefreshToken(),
                refreshToken.getUser().getEmail())) {

            throw new UnauthorizedException("Invalid refresh token");
        }

        String accessToken =
                jwtService.generateAccessToken(
                        refreshToken.getUser().getEmail()
                );

        return new RefreshTokenResponse(
                accessToken,
                "Bearer"
        );
    }

    public LogoutResponse logout(RefreshTokenRequest request) {

        RefreshToken refreshToken = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() ->
                        new UnauthorizedException("Invalid refresh token"));

        refreshTokenRepository.delete(refreshToken);

        return new LogoutResponse(
                "Logged out successfully"
        );
    }


}