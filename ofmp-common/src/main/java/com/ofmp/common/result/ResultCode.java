package com.ofmp.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    FAIL(500, "系统异常"),

    PARAM_ERROR(400, "参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),

    USER_NOT_FOUND(1001, "用户不存在"),
    USER_PASSWORD_ERROR(1002, "密码错误"),
    USER_ALREADY_EXIST(1003, "用户已存在"),

    INVENTORY_NOT_FOUND(2001, "库存信息不存在"),
    INVENTORY_INSUFFICIENT(2002, "库存不足"),

    ORDER_NOT_FOUND(3001, "订单不存在"),
    ORDER_STATUS_ERROR(3002, "订单状态异常"),
    ORDER_CREATE_FAIL(3003, "订单创建失败"),

    PAYMENT_FAIL(4001, "支付失败"),
    PAYMENT_NOT_FOUND(4002, "支付记录不存在"),

    LOGISTICS_NOT_FOUND(5001, "物流信息不存在"),

    SERVICE_UNAVAILABLE(6001, "服务不可用");

    private final Integer code;
    private final String message;
}
