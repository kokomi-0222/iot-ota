package com.example.mapper;

import com.example.entity.IotOtaEntity;

import java.util.List;

@Mapper(componentModel = "spring") // 交给 Spring 管理
public interface IotOtaMapper {

    IotOtaEntity selectByProjectId(String ProjectId);


    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toDto(User user);
    List<UserDto> toDtoList(List<User> users);

}