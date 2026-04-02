
package org.example.smartagricultruebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.smartagricultruebackend.entity.ControlCommand;
import org.example.smartagricultruebackend.repository.ControlCommandRepository;
import org.example.smartagricultruebackend.service.ControlCommandService;
import org.springframework.stereotype.Service;

@Service
public class ControlCommandServiceImpl extends ServiceImpl<ControlCommandRepository, ControlCommand>
        implements ControlCommandService {
}
