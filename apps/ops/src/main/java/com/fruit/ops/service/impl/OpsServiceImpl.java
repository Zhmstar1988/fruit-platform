package com.fruit.ops.service.impl;

import com.fruit.ops.service.OpsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OpsServiceImpl implements OpsService {
    @Override
    public void healthCheck() { log.debug("fruit-ops healthCheck ok"); }
}
