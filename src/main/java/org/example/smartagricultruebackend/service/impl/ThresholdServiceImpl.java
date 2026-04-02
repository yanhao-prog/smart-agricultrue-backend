
package org.example.smartagricultruebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.smartagricultruebackend.entity.Threshold;
import org.example.smartagricultruebackend.repository.ThresholdRepository;
import org.example.smartagricultruebackend.service.ThresholdService;
import org.springframework.stereotype.Service;

@Service
// 泛型必须是 <ThresholdRepository, Threshold>，和 Mapper、实体类完全对应
public class ThresholdServiceImpl extends ServiceImpl<ThresholdRepository, Threshold> implements ThresholdService {
    // 无需额外方法，ServiceImpl 自动实现所有 IService 方法
}