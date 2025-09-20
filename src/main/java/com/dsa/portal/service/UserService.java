package com.dsa.portal.service;

import com.dsa.portal.entities.LinkUserLocation;
import com.dsa.portal.entities.Location;
import com.dsa.portal.entities.User;
import com.dsa.portal.mapper.UserMapper;
import com.dsa.portal.repository.LinkUserLocationRepository;
import com.dsa.portal.repository.LocationRepository;
import com.dsa.portal.repository.UserRepository;
import com.dsa.portal.request.UserRequest;
import com.dsa.portal.response.UserResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final LocationRepository locationRepository;
    private final LinkUserLocationRepository linkUserLocationRepository;

    public List<UserResponse> findAll() {
        return userRepository.findAllActiveUsers().stream()
                .map(userMapper::userToUserResponse)
                .toList();
    }

    public UserResponse findById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        return userMapper.userToUserResponse(user);
    }

    public UserResponse register(UserRequest request) {
        User user = userMapper.userRequestToUser(request, passwordEncoder);

        Location location = locationRepository.findById(request.getLocationId())
                .orElseThrow(() -> new EntityNotFoundException("Location not found with id: " + request.getLocationId()));

        User savedUser = userRepository.save(user);
        linkUserLocationRepository.save(LinkUserLocation.builder().user(savedUser).location(location).build());
        return userMapper.userToUserResponse(userRepository.save(user));
    }

    public UserResponse update(Integer id, UserRequest request) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        userMapper.updateUserFromRequest(request, existingUser);

        if (request.getLocationId() != null) {
            LinkUserLocation linkUserLocation = linkUserLocationRepository.findByUserIdAndLocationId(existingUser.getId(), request.getLocationId())
                    .orElseThrow(() -> new EntityNotFoundException("Location not found with id: " + request.getLocationId()));

            Location location = locationRepository.findById(request.getLocationId())
                            .orElseThrow(() -> new EntityNotFoundException("Location not found with id: " + request.getLocationId()));

            linkUserLocation.setLocation(location);
            linkUserLocationRepository.save(linkUserLocation);
        }
        return userMapper.userToUserResponse(userRepository.save(existingUser));
    }

    public UserResponse delete(Integer id) {
    }
}
