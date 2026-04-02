
package org.example.smartagricultruebackend.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.smartagricultruebackend.entity.Threshold;

// 必须继承 BaseMapper<Threshold>，这是 MyBatis-Plus 的核心要求
@Mapper
public interface ThresholdRepository extends BaseMapper<Threshold> {
    // 无需额外方法，BaseMapper 自带所有 CRUD
}