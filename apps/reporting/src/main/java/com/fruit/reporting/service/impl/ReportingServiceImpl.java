package com.fruit.reporting.service.impl;

import com.fruit.reporting.service.ReportingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ReportingServiceImpl implements ReportingService {
    @Override
    public void healthCheck() { log.debug("fruit-reporting healthCheck ok"); }
}
