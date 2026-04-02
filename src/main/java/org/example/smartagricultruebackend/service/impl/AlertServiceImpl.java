package org.example.smartagricultruebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.smartagricultruebackend.entity.Alert;
import org.example.smartagricultruebackend.repository.AlertRepository;
import org.example.smartagricultruebackend.service.AlertService;
import org.springframework.stereotype.Service;

@Service
public class AlertServiceImpl extends ServiceImpl<AlertRepository, Alert>
        implements AlertService {

}
