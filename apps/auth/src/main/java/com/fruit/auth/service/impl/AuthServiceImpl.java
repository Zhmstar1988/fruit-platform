package com.fruit.auth.service.impl;

import com.fruit.auth.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public void healthCheck() { log.debug("fruit-auth healthCheck ok"); }
}
