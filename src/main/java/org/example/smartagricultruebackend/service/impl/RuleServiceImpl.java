
package org.example.smartagricultruebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.smartagricultruebackend.entity.Rule;
import org.example.smartagricultruebackend.repository.RuleRepository;
import org.example.smartagricultruebackend.service.RuleService;
import org.springframework.stereotype.Service;

@Service
public class RuleServiceImpl extends ServiceImpl<RuleRepository, Rule>
        implements RuleService {
}
