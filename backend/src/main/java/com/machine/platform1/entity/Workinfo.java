package com.machine.platform1.entity;

import org.springframework.stereotype.Component;

import javax.persistence.Table;
import java.io.Serializable;

@Table(name = "WorkInfo")
@Component
public class Workinfo implements Serializable {


    private String publisher;

    private String workType;

    private String workDescribe;

    private String workPos;

    private String workTime;

    private static final long serialVersionUID = 1L;


    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher == null ? null : publisher.trim();
    }

    public String getWorkType() {
        return workType;
    }

    public void setWorkType(String workType) {
        this.workType = workType == null ? null : workType.trim();
    }

    public String getWorkDescribe() {
        return workDescribe;
    }

    public void setWorkDescribe(String workDescribe) {
        this.workDescribe = workDescribe == null ? null : workDescribe.trim();
    }

    public String getWorkPos() {
        return workPos;
    }

    public void setWorkPos(String workPos) {
        this.workPos = workPos == null ? null : workPos.trim();
    }

    public String getWorkTime() {
        return workTime;
    }

    public void setWorkTime(String workTime) {
        this.workTime = workTime == null ? null : workTime.trim();
    }
}