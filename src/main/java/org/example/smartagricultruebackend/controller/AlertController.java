package org.example.smartagricultruebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.smartagricultruebackend.common.R;
import org.example.smartagricultruebackend.entity.Alert;
import org.example.smartagricultruebackend.service.AlertService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @Resource
    private AlertService alertService;

    /**
     * 分页查询预警记录
     */
    @GetMapping
    public R<Page<Alert>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long deviceId,
            @RequestParam(required = false) Boolean isHandled
    ) {
        LambdaQueryWrapper<Alert> wrapper = new LambdaQueryWrapper<>();

        if (deviceId != null) {
            wrapper.eq(Alert::getDeviceId, deviceId);
        }
        if (isHandled != null) {
            wrapper.eq(Alert::getIsHandled, isHandled);
        }

        wrapper.orderByDesc(Alert::getAlertTime);
        Page<Alert> result = alertService.page(new Page<>(page, size), wrapper);

        return R.success(result);
    }

    /**
     * 根据ID查询预警
     */
    @GetMapping("/{id}")
    public R<Alert> getById(@PathVariable Long id) {
        Alert alert = alertService.getById(id);
        return R.success(alert);
    }

    /**
     * 标记预警为已处理
     */
    @PutMapping("/handle/{id}")
    public R<Boolean> handle(@PathVariable Long id) {
        Alert alert = alertService.getById(id);
        if (alert == null) {
            return R.fail("预警不存在");
        }
        alert.setIsHandled(true);
        boolean ok = alertService.updateById(alert);
        return R.success(ok);
    }

    /**
     * 删除预警
     */
    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable Long id) {
        boolean ok = alertService.removeById(id);
        return R.success(ok);
    }
}
