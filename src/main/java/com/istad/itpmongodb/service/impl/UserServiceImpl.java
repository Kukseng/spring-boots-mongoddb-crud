package com.istad.itpmongodb.service.impl;

import com.istad.itpmongodb.domain.User;
import com.istad.itpmongodb.dto.FilterDto;
import com.istad.itpmongodb.dto.UserReponse;
import com.istad.itpmongodb.dto.UserUpdate;
import com.istad.itpmongodb.filter.FilteringFactory;
import com.istad.itpmongodb.mapper.UserMapper;
import com.istad.itpmongodb.repository.UserRepository;
import com.istad.itpmongodb.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserReponse> filter(FilterDto filter, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<User> filteredName = userRepository.findAllWithFilter(User.class,
                FilteringFactory.parseFromParams(filter.filter(), User.class), pageable);

        return filteredName.map(userMapper::toUserReponse);
    }

    @Override
    public Page<UserReponse> findAll(int page, int size) {

        Sort sort = Sort.by(Sort.Direction.DESC, "name");
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> users = userRepository.findAll(pageable);
        return users
                .map(userMapper::toUserReponse);
    }

    @Override
    public UserReponse findById(String id) {
        return userRepository.findById(id).map(userMapper::toUserReponse).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User with id " + id + " not found"
        )
        );


    }

    @Override
    public UserReponse updateUser(UserUpdate userUpdate, String id) {

            User user = userRepository.findById(id).orElseThrow(
                    ()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"" +
                            "User with id " + id + " not found")
            );

            userMapper.toUserUpdateResponse(userUpdate,user);
            user = userRepository.save(user);

            return userMapper.toUserReponse(user);


    }

    @Override
    public void deleteById(String id) {

        User user = userRepository.findById(id).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"" +
                        "User with id " + id + " not found")
        );

        userRepository.delete(user);

    }
}
