
package org.example.smartagricultruebackend.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.smartagricultruebackend.entity.Rule;

@Mapper
public interface RuleRepository extends BaseMapper<Rule> {
}
