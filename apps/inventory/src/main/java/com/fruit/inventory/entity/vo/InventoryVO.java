package com.fruit.inventory.entity.vo;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class InventoryVO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String code;
    private String name;
    private Integer status;
    private LocalDateTime createdAt;
}
