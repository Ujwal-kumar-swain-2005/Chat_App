package com.example.ChatAppWebSock.service;

import com.example.ChatAppWebSock.config.TokenProvider;
import com.example.ChatAppWebSock.exception.UserException;
import com.example.ChatAppWebSock.model.User;
import com.example.ChatAppWebSock.repository.UserRepository;
import com.example.ChatAppWebSock.request.UpdateUserRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final TokenProvider tokenProvider;
    private final CachedUserService cachedUserService;

    public UserServiceImpl(UserRepository userRepository,
                           TokenProvider tokenProvider,
                           CachedUserService cachedUserService) {
        this.userRepository = userRepository;
        this.tokenProvider = tokenProvider;
        this.cachedUserService = cachedUserService;
    }

    @Override
    public User findUserById(Integer id) throws UserException {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserException("User Not Found"));
    }

    @Override
    public User findUserByProfile(String jwt) throws UserException {
        String email = tokenProvider.getEmailFromToken(jwt);
        User user = cachedUserService.getUserByEmail(email);

        if (user == null) {
            throw new UserException("User not found in DB or cache");
        }
        return user;
    }

    @Override
    public User registerUser(User user) throws UserException {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new UserException("Email Seems to be already registered");
        }

        User savedUser = userRepository.save(user);

        cachedUserService.removeUserFromCache(user.getEmail());

        return savedUser;
    }

    @Override
    public User updateUser(Integer userId, UpdateUserRequest req) throws UserException {
        User user = findUserById(userId);

        if (req.getFull_name() != null)
            user.setFull_name(req.getFull_name());

        if (req.getProfile_picture() != null)
            user.setProfile_picture(req.getProfile_picture());

        User updatedUser = userRepository.save(user);

        cachedUserService.removeUserFromCache(user.getEmail());

        return updatedUser;
    }

    @Override
    public List<User> searchUser(String query) {
        return userRepository.searchUser(query);
    }
}
