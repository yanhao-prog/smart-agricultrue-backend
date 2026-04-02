package org.example.smartagricultruebackend.common;

import lombok.Data;

/**
 * 统一响应结果封装类
 * @param <T> 响应数据泛型
 */
@Data
public class R<T> {
    /**
     * 响应码：200 成功，500 失败
     */
    private Integer code;
    /**
     * 响应消息
     */
    private String msg;
    /**
     * 响应数据
     */
    private T data;

    // ====================== 成功响应方法 ======================
    /**
     * 成功响应（带数据）
     */
    public static <T> R<T> success(T data) {
        R<T> r = new R<>();
        r.setCode(200);
        r.setMsg("操作成功");
        r.setData(data);
        return r;
    }

    /**
     * 成功响应（无数据）
     */
    public static <T> R<T> success() {
        return success(null);
    }

    // ====================== 失败响应方法 ======================
    /**
     * 失败响应（自定义消息 + 自定义状态码）
     */
    public static <T> R<T> fail(Integer code, String msg) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setMsg(msg);
        r.setData(null);
        return r;
    }

    /**
     * 失败响应（自定义消息，默认状态码 500）
     */
    public static <T> R<T> fail(String msg) {
        return fail(500, msg);
    }

    /**
     * 失败响应（默认消息，默认状态码 500）
     */
    public static <T> R<T> fail() {
        return fail(500, "操作失败");
    }
}