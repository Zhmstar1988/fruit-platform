package com.fruit.inventory.service.impl;

import com.fruit.inventory.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InventoryServiceImpl implements InventoryService {
    @Override
    public void healthCheck() { log.debug("fruit-inventory healthCheck ok"); }
}
