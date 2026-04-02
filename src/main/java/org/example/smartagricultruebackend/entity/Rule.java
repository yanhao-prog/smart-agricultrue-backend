
package org.example.smartagricultruebackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_rule")
public class Rule {

    @TableId(type = IdType.AUTO)
    private Long id;

    // 规则名称
    private String ruleName;

    // 设备ID
    private Long deviceId;

    // 传感器类型
    private String sensorType;

    // 条件：> 或 <
    private String condition;

    // 阈值
    private Double thresholdValue;

    // 执行动作：告警/开关设备
    private String action;

    // 状态：0禁用 1启用
    private Integer status;

    // 创建时间
    private LocalDateTime createTime;
}
