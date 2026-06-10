package com.aryan.bhfl.controller;

import com.aryan.bhfl.dto.RequestDTO;
import com.aryan.bhfl.dto.ResponseDTO;
import com.aryan.bhfl.service.BfhlServiceInterface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlServiceInterface service;

    @PostMapping
    public ResponseDTO processData(@RequestBody RequestDTO request) {

        return service.processData(request);

    }
}