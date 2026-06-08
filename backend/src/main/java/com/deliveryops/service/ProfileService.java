package com.deliveryops.service;

import com.deliveryops.dto.DtoMapper;
import com.deliveryops.dto.ProfileUpdateRequest;
import com.deliveryops.dto.UserResponse;
import com.deliveryops.entity.User;
import com.deliveryops.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final CurrentUserService currentUserService;
    private final UserRepository userRepository;

    public UserResponse getProfile() {
        return DtoMapper.toUserResponse(currentUserService.getCurrentUser());
    }

    public UserResponse updateProfile(ProfileUpdateRequest request) {
        User user = currentUserService.getCurrentUser();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setProfileImageUrl(request.getProfileImageUrl());
        userRepository.save(user);
        return DtoMapper.toUserResponse(user);
    }
}
