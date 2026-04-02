
package org.example.smartagricultruebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.smartagricultruebackend.common.R;
import org.example.smartagricultruebackend.entity.Rule;
import org.example.smartagricultruebackend.service.RuleService;
import org.springframework.web.bind.annotation.*;

        import jakarta.annotation.Resource;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/rules")
public class RuleController {

    @Resource
    private RuleService ruleService;

    // 分页查询规则
    @GetMapping
    public R<Page<Rule>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long deviceId,
            @RequestParam(required = false) Integer status
    ) {
        LambdaQueryWrapper<Rule> wrapper = new LambdaQueryWrapper<>();
        if (deviceId != null) {
            wrapper.eq(Rule::getDeviceId, deviceId);
        }
        if (status != null) {
            wrapper.eq(Rule::getStatus, status);
        }
        wrapper.orderByDesc(Rule::getCreateTime);

        Page<Rule> result = ruleService.page(new Page<>(page, size), wrapper);
        return R.success(result);
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public R<Rule> getById(@PathVariable Long id) {
        Rule rule = ruleService.getById(id);
        return R.success(rule);
    }

    // 新增规则
    @PostMapping
    public R<Boolean> add(@RequestBody Rule rule) {
        rule.setCreateTime(LocalDateTime.now());
        boolean ok = ruleService.save(rule);
        return R.success(ok);
    }

    // 修改规则
    @PutMapping
    public R<Boolean> update(@RequestBody Rule rule) {
        boolean ok = ruleService.updateById(rule);
        return R.success(ok);
    }

    // 启用/禁用规则
    @PutMapping("/status/{id}")
    public R<Boolean> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        Rule rule = ruleService.getById(id);
        if (rule == null) {
            return R.fail("规则不存在");
        }
        rule.setStatus(status);
        boolean ok = ruleService.updateById(rule);
        return R.success(ok);
    }

    // 删除规则
    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable Long id) {
        boolean ok = ruleService.removeById(id);
        return R.success(ok);
    }
}
