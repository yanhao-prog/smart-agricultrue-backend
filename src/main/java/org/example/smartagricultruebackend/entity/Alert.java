package org.example.smartagricultruebackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("t_alert")
public class Alert {

    @TableId(type = IdType.AUTO)
    private Long id;

    // 设备ID
    private Long deviceId;

    // 传感器类型：温度/湿度/光照等
    private String sensorType;

    // 当前值
    private Double currentValue;

    // 阈值下限
    private Double minThreshold;

    // 阈值上限
    private Double maxThreshold;

    // 预警级别：low/high
    private String alertLevel;

    // 预警信息
    private String alertMessage;

    // 预警时间
    private LocalDateTime alertTime;

    // 是否已处理
    private Boolean isHandled;
}
