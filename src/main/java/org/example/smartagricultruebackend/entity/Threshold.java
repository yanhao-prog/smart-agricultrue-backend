package org.example.smartagricultruebackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

@TableName("t_threshold")
public class Threshold {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long deviceId;
    private String sensorType;
    private Double minValue;
    private Double maxValue;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 无参构造（MyBatis-Plus 必须）
    public Threshold() {}

    // 全参构造（可选）
    public Threshold(Long id, Long deviceId, String sensorType, Double minValue, Double maxValue, LocalDateTime createTime, LocalDateTime updateTime) {
        this.id = id;
        this.deviceId = deviceId;
        this.sensorType = sensorType;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    // 所有字段 getter/setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDeviceId() { return deviceId; }
    public void setDeviceId(Long deviceId) { this.deviceId = deviceId; }
    public String getSensorType() { return sensorType; }
    public void setSensorType(String sensorType) { this.sensorType = sensorType; }
    public Double getMinValue() { return minValue; }
    public void setMinValue(Double minValue) { this.minValue = minValue; }
    public Double getMaxValue() { return maxValue; }
    public void setMaxValue(Double maxValue) { this.maxValue = maxValue; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }

    // toString（可选，方便日志）
    @Override
    public String toString() {
        return "Threshold{" +
                "id=" + id +
                ", deviceId=" + deviceId +
                ", sensorType='" + sensorType + '\'' +
                ", minValue=" + minValue +
                ", maxValue=" + maxValue +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}