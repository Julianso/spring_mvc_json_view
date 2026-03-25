package com.itk.json_view.service;

import com.itk.json_view.exception.users.UserAlreadyExistsException;
import com.itk.json_view.exception.users.UserNotFoundException;
import com.itk.json_view.repository.UserRepository;
import com.itk.json_view.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User create(User userDTO) {
        Optional<User> user = userRepository.getByEmail(userDTO.getEmail());
        if (user.isPresent()) {
            throw new UserAlreadyExistsException(userDTO.getEmail());
        }
        return userRepository.save(userDTO);
    }

    public Optional<User> getById(Long id) {
        return userRepository.findById(id);
    }

    public User update(Long id, User userDetails) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setName(userDetails.getName());
                    user.setEmail(userDetails.getEmail());
                    return userRepository.save(user);
                }).orElseThrow(() -> new UserNotFoundException(id));
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }
}
