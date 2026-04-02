
package org.example.smartagricultruebackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.smartagricultruebackend.entity.Alert;
import org.example.smartagricultruebackend.entity.ControlCommand;
import org.example.smartagricultruebackend.entity.Rule;
import org.example.smartagricultruebackend.service.*;
        import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RuleEngineServiceImpl implements RuleEngineService {

    @Resource
    private RuleService ruleService;
    @Resource
    private AlertService alertService;
    @Resource
    private ControlCommandService controlCommandService;

    @Override
    public void checkAndExecuteRules(Long deviceId, String sensorType, Double value) {
        // 1. 查询该设备、该传感器下的所有启用规则
        LambdaQueryWrapper<Rule> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Rule::getDeviceId, deviceId)
                .eq(Rule::getSensorType, sensorType)
                .eq(Rule::getStatus, 1); // 仅匹配启用的规则
        List<Rule> matchedRules = ruleService.list(wrapper);

        for (Rule rule : matchedRules) {
            // 2. 匹配规则条件
            boolean isTrigger = false;
            String alertLevel = null;
            String alertMsg = null;
            String controlCommand = null;

            switch (rule.getCondition()) {
                case ">":
                    isTrigger = value > rule.getThresholdValue();
                    alertLevel = "high";
                    alertMsg = sensorType + "过高（当前值：" + value + "，阈值：" + rule.getThresholdValue() + "）";
                    break;
                case "<":
                    isTrigger = value < rule.getThresholdValue();
                    alertLevel = "low";
                    alertMsg = sensorType + "过低（当前值：" + value + "，阈值：" + rule.getThresholdValue() + "）";
                    break;
                default:
                    continue;
            }

            // 3. 规则触发：生成预警
            if (isTrigger) {
                Alert alert = new Alert();
                alert.setDeviceId(deviceId);
                alert.setSensorType(sensorType);
                alert.setCurrentValue(value);
                alert.setMinThreshold(rule.getCondition().equals("<") ? rule.getThresholdValue() : null);
                alert.setMaxThreshold(rule.getCondition().equals(">") ? rule.getThresholdValue() : null);
                alert.setAlertLevel(alertLevel);
                alert.setAlertMessage(alertMsg);
                alert.setAlertTime(LocalDateTime.now());
                alert.setIsHandled(false);
                alertService.save(alert);

                // 4. 生成控制指令（根据规则配置的动作）
                controlCommand = rule.getAction();
                ControlCommand command = new ControlCommand();
                command.setDeviceId(deviceId);
                command.setCommand(controlCommand);
                command.setStatus(0);
                command.setOperator("SYSTEM"); // 规则自动触发
                command.setCreateTime(LocalDateTime.now());
                controlCommandService.save(command);

                // 这里调用后端A的指令转发接口（需和A约定）
                // restTemplate.postForObject("http://a-service/api/forward", command, Void.class);
            }
        }
    }

    @Override
    public void executeAllRules() {
        // 定时任务：批量执行所有规则（兜底，防止实时监听漏触发）
        // 实际需从后端A获取所有设备的最新传感器数据，这里简化
        List<Rule> allEnabledRules = ruleService.list(new LambdaQueryWrapper<Rule>().eq(Rule::getStatus, 1));
        for (Rule rule : allEnabledRules) {
            // 模拟从后端A获取最新值，实际调用A的接口
            // Double latestValue = restTemplate.getForObject("http://a-service/api/data/" + rule.getDeviceId() + "/" + rule.getSensorType(), Double.class);
            // checkAndExecuteRules(rule.getDeviceId(), rule.getSensorType(), latestValue);
        }
    }
}