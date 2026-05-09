package com.ofmp.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_logistics")
public class Logistics {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private String logisticsNo;

    private String logisticsCompany;

    private String receiverName;

    private String receiverPhone;

    private String receiverAddress;

    private String senderName;

    private String senderPhone;

    private String senderAddress;

    private Integer status;

    private LocalDateTime shipTime;

    private LocalDateTime receiveTime;

    @TableLogic
    @TableField(select = false)
    private Integer deleted;

    @TableField(fill = com.baomidou.mybatisplus.annotation.FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
