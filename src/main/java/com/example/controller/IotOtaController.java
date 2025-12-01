package com.example.controller;

import com.example.common.Result;

import jakarta.annotation.Resource;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.service.IotOtaService;


@RestController
@RequestMapping("/api")
public class IotOtaController {

    @Resource
    IotOtaService iotOtaService;

    @GetMapping("/")
    public Result sayHello() {
        return Result.success("hello, world");
    }

    @GetMapping("/getOtaInfoByProjectId")
    public Result getOtaInfoByProjectId(@RequestParam String ProjectId) {
        return Result.success(iotOtaService.selectByProjectId(ProjectId));
    }

}


