package com.flashsale.common.dto;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class SeckillOrderDTO implements Serializable {
    private Long userId;
    private Long seckillId;
    private Long productId;
    private BigDecimal price;
    private Integer quantity;
}
