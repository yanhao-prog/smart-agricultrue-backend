
package org.example.smartagricultruebackend.config;

import org.example.smartagricultruebackend.service.RuleEngineService;
import jakarta.annotation.Resource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RuleEngineScheduledTask {

    @Resource
    private RuleEngineService ruleEngineService;

    // 每5分钟执行一次所有规则，兜底触发
    @Scheduled(fixedRate = 300000)
    public void scheduledRuleCheck() {
        ruleEngineService.executeAllRules();
    }
}
