
package org.example.smartagricultruebackend.service;

import org.example.smartagricultruebackend.entity.Alert;
import org.example.smartagricultruebackend.entity.ControlCommand;
import org.example.smartagricultruebackend.entity.Rule;
import java.util.List;

public interface RuleEngineService {

    /**
     * 监听传感器数据，匹配规则，生成预警和控制指令
     * @param deviceId 设备ID
     * @param sensorType 传感器类型
     * @param value 传感器最新值
     */
    void checkAndExecuteRules(Long deviceId, String sensorType, Double value);

    /**
     * 批量执行所有规则（定时任务调用）
     */
    void executeAllRules();
}
