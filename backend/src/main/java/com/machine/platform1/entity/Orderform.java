package com.machine.platform1.entity;

import org.springframework.stereotype.Component;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
@Table(name="OrderForm")
@Component
public class Orderform implements Serializable {


//    @Id
//    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private String id;



    private String status;

    private String machineOwner;

    private String machineType;

    private String workPublisher;

    private String workTime;

    private String workPos;

    private String workArea;



    private static final long serialVersionUID = 1L;


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMachineOwner() {
        return machineOwner;
    }

    public void setMachineOwner(String machineOwner) {
        this.machineOwner = machineOwner == null ? null : machineOwner.trim();
    }

    public String getMachineType() {
        return machineType;
    }

    public void setMachineType(String machineType) {
        this.machineType = machineType == null ? null : machineType.trim();
    }

    public String getWorkPublisher() {
        return workPublisher;
    }

    public void setWorkPublisher(String workPublisher) {
        this.workPublisher = workPublisher == null ? null : workPublisher.trim();
    }

    public String getWorkTime() {
        return workTime;
    }

    public void setWorkTime(String workTime) {
        this.workTime = workTime == null ? null : workTime.trim();
    }

    public String getWorkPos() {
        return workPos;
    }

    public void setWorkPos(String workPos) {
        this.workPos = workPos == null ? null : workPos.trim();
    }

    public String getWorkArea() {
        return workArea;
    }

    public void setWorkArea(String workArea) {
        this.workArea = workArea == null ? null : workArea.trim();
    }


}