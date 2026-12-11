package com.fruit.user.service.impl;

import com.fruit.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Override
    public void healthCheck() { log.debug("fruit-user healthCheck ok"); }
}
