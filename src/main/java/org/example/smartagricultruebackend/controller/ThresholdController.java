package org.example.smartagricultruebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.smartagricultruebackend.common.R;
import org.example.smartagricultruebackend.entity.Threshold;
import org.example.smartagricultruebackend.service.ThresholdService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import org.example.smartagricultruebackend.vo.DeviceVO;
import java.util.ArrayList;
import java.util.List;
/**
 * 阈值管理API控制器
 * 对应需求：GET/POST/PUT /api/thresholds（阈值CRUD）
 */
@RestController
@RequestMapping("/api/thresholds") // 接口统一前缀
public class ThresholdController {

    @Resource // 自动注入ThresholdService
    private ThresholdService thresholdService;

    /**
     * 分页查询阈值列表
     * GET /api/thresholds?page=1&size=10&deviceId=1
     */
    @GetMapping
    public R<Page<Threshold>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long deviceId) {

        // 构建查询条件：如果传了deviceId，按设备ID过滤
        LambdaQueryWrapper<Threshold> wrapper = new LambdaQueryWrapper<>();
        if (deviceId != null) {
            wrapper.eq(Threshold::getDeviceId, deviceId);
        }
        wrapper.orderByDesc(Threshold::getUpdateTime); // 按更新时间倒序

        // 分页查询
        Page<Threshold> pageResult = thresholdService.page(new Page<>(page, size), wrapper);
        return R.success(pageResult);
    }

    /**
     * 根据ID查询阈值详情
     * GET /api/thresholds/{id}
     */
    @GetMapping("/{id}")
    public R<Threshold> getById(@PathVariable Long id) {
        Threshold threshold = thresholdService.getById(id);
        return R.success(threshold);
    }

    /**
     * 新增阈值配置
     * POST /api/thresholds
     */
    @PostMapping
    public R<Boolean> add(@RequestBody Threshold threshold) {
        // 自动设置创建/更新时间
        threshold.setCreateTime(LocalDateTime.now());
        threshold.setUpdateTime(LocalDateTime.now());
        boolean result = thresholdService.save(threshold);
        return R.success(result);
    }

    /**
     * 更新阈值配置
     * PUT /api/thresholds/{id}
     */
    @PutMapping("/{id}")
    public R<Boolean> update(@PathVariable Long id, @RequestBody Threshold threshold) {
        // 校验ID
        threshold.setId(id);
        threshold.setUpdateTime(LocalDateTime.now());
        boolean result = thresholdService.updateById(threshold);
        return R.success(result);
    }

    /**
     * 删除阈值配置
     * DELETE /api/thresholds/{id}
     */
    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable Long id) {
        boolean result = thresholdService.removeById(id);
        return R.success(result);
    }
    @GetMapping("/devices")
    public R<List<DeviceVO>> getDeviceList() {
        List<DeviceVO> list = new ArrayList<>();
        list.add(new DeviceVO(1L, "设备1"));
        list.add(new DeviceVO(2L, "设备2"));
        return R.success(list);
    }

}
