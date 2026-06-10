package com.aryan.bhfl.service;

import com.aryan.bhfl.dto.RequestDTO;
import com.aryan.bhfl.dto.ResponseDTO;

public interface BfhlServiceInterface {

    ResponseDTO processData(RequestDTO request);

}