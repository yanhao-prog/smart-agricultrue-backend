package org.example.smartagricultruebackend.vo;

import lombok.Data;

/**
 * 设备视图对象（给阈值模块前端下拉框使用）
 */
@Data
public class DeviceVO {
    /** 设备ID */
    private Long id;
    /** 设备名称 */
    private String name;

    /** 无参构造 */
    public DeviceVO() {}

    /** 有参构造 */
    public DeviceVO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}