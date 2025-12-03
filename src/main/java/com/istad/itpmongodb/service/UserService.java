package com.istad.itpmongodb.service;

import com.istad.itpmongodb.domain.User;
import com.istad.itpmongodb.dto.FilterDto;
import com.istad.itpmongodb.dto.UserReponse;
import com.istad.itpmongodb.dto.UserUpdate;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {

   Page<UserReponse> findAll(int page, int size);

   UserReponse findById(String id);

   UserReponse updateUser(UserUpdate userUpdate,String id);


    Page<UserReponse> filter(FilterDto filter, int page, int size);


   void deleteById(String id);
}
