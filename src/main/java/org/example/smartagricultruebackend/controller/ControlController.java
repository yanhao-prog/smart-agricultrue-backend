
package org.example.smartagricultruebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.smartagricultruebackend.common.R;
import org.example.smartagricultruebackend.entity.ControlCommand;
import org.example.smartagricultruebackend.service.ControlCommandService;
import org.springframework.web.bind.annotation.*;
        import jakarta.annotation.Resource;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/control")
public class ControlController {

    @Resource
    private ControlCommandService controlCommandService;

    // 1. 前端手动发送控制指令（核心需求）
    @PostMapping
    public R<Boolean> sendControlCommand(@RequestBody ControlCommand command) {
        // 校验权限（这里简化，实际可加权限校验逻辑）
        if (command.getDeviceId() == null || command.getCommand() == null) {
            return R.fail("设备ID和指令不能为空");
        }

        // 初始化指令状态
        command.setStatus(0); // 待执行
        command.setOperator("USER"); // 前端手动操作
        command.setCreateTime(LocalDateTime.now());

        boolean save = controlCommandService.save(command);
        // 这里调用后端A的指令转发接口（需和A约定接口，示例留空）
        // restTemplate.postForObject("http://a-service/api/forward", command, Void.class);
        return R.success(save);
    }

    // 2. 分页查询控制指令历史
    @GetMapping
    public R<Page<ControlCommand>> pageCommands(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long deviceId,
            @RequestParam(required = false) Integer status
    ) {
        LambdaQueryWrapper<ControlCommand> wrapper = new LambdaQueryWrapper<>();
        if (deviceId != null) wrapper.eq(ControlCommand::getDeviceId, deviceId);
        if (status != null) wrapper.eq(ControlCommand::getStatus, status);
        wrapper.orderByDesc(ControlCommand::getCreateTime);

        Page<ControlCommand> result = controlCommandService.page(new Page<>(page, size), wrapper);
        return R.success(result);
    }

    // 3. 更新指令执行状态（后端A执行后回调）
    @PutMapping("/status/{id}")
    public R<Boolean> updateCommandStatus(
            @PathVariable Long id,
            @RequestParam Integer status,
            @RequestParam(required = false) String executeTime
    ) {
        ControlCommand command = controlCommandService.getById(id);
        if (command == null) return R.fail("指令不存在");

        command.setStatus(status);
        if (executeTime != null) {
            command.setExecuteTime(LocalDateTime.parse(executeTime));
        } else {
            command.setExecuteTime(LocalDateTime.now());
        }

        boolean update = controlCommandService.updateById(command);
        return R.success(update);
    }

    // 4. 删除指令历史
    @DeleteMapping("/{id}")
    public R<Boolean> deleteCommand(@PathVariable Long id) {
        boolean remove = controlCommandService.removeById(id);
        return R.success(remove);
    }
}