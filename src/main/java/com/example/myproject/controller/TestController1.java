package com.example.myproject.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/test1")
@RequiredArgsConstructor
public class TestController1 {

    @PostMapping("/deleteTestInspect")
    public void deleteTestInspect() {

    }
}
