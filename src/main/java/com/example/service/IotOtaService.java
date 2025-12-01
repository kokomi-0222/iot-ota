package com.example.service;

import com.example.entity.IotOtaEntity;
import com.example.exception.CustomerException;

import jakarta.annotation.Resource;

import org.springframework.stereotype.Service;

import com.example.mapper.IotOtaMapper;



@Service
public class IotOtaService {

    
    @Resource
    IotOtaMapper iotOtaMapper;

    public IotOtaEntity selectByProjectId(String ProjectId) throws CustomerException {
        IotOtaEntity iotOtaEntity = iotOtaMapper.selectByProjectId(ProjectId);
        if (iotOtaEntity == null) {
            throw new CustomerException("未找到该项目下的OTA信息");
        }
        return iotOtaEntity;
    }

}