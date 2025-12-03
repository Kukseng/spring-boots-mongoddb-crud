package com.istad.itpmongodb.controller;

import com.istad.itpmongodb.domain.User;
import com.istad.itpmongodb.dto.FilterDto;
import com.istad.itpmongodb.dto.UserReponse;
import com.istad.itpmongodb.dto.UserUpdate;
import com.istad.itpmongodb.repository.UserRepository;
import com.istad.itpmongodb.service.UserService;
//import com.oracle.svm.core.annotate.Delete;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/filter")
    public Page<UserReponse> filter(@RequestBody FilterDto filter, @RequestParam(required = false, defaultValue = "0") int page,
                                    @RequestParam(required = false, defaultValue = "25") int size) {
        return userService.filter(filter, page, size);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<UserReponse> findAll(
            @RequestParam(required = false,defaultValue = "0" )int page,
            @RequestParam(required = false,defaultValue = "20") int size
    ) {
        return userService.findAll(page,size);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserReponse findById(
            @PathVariable String id) {
        return userService.findById(id);
    }


    @PostMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public UserReponse createUser(@RequestBody UserUpdate userUpdate, @PathVariable String id) {

        return userService.updateUser(userUpdate, id);

    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable String id) {
        userService.deleteById(id);
    }


}
