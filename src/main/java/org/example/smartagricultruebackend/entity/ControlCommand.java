
package org.example.smartagricultruebackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("t_control_command")
public class ControlCommand {

    @TableId(type = IdType.AUTO)
    private Long id;

    // 目标设备ID
    private Long deviceId;

    // 控制指令（如"OPEN_WATER_PUMP"、"CLOSE_FAN"）
    private String command;

    // 指令状态：0待执行 1执行中 2已执行 3执行失败
    private Integer status;

    // 操作人（前端手动控制时记录，规则触发时为"SYSTEM"）
    private String operator;

    // 创建时间
    private LocalDateTime createTime;

    // 执行时间
    private LocalDateTime executeTime;
}
