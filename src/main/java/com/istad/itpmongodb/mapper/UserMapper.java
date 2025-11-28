package com.istad.itpmongodb.mapper;

import com.istad.itpmongodb.domain.User;
import com.istad.itpmongodb.dto.UserReponse;
import com.istad.itpmongodb.dto.UserUpdate;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserReponse toUserReponse(User user);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
   void toUserUpdateResponse(UserUpdate userUpdate,@MappingTarget User user);

}
