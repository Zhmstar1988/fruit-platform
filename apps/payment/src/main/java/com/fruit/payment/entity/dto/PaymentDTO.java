package com.fruit.payment.entity.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class PaymentDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String code;
    private String name;
    private Integer status;
}
