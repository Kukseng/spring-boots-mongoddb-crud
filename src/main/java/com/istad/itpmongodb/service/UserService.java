package com.istad.itpmongodb.service;

import com.istad.itpmongodb.domain.User;
import com.istad.itpmongodb.dto.UserReponse;
import com.istad.itpmongodb.dto.UserUpdate;

import java.util.List;

public interface UserService {

   List<UserReponse> findAll();

   UserReponse findById(String id);

   UserReponse updateUser(UserUpdate userUpdate,String id);


   void deleteById(String id);
}
