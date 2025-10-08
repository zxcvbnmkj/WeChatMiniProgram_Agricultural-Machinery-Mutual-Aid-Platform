package com.machine.platform1.entity;

import org.springframework.stereotype.Component;

import javax.persistence.Table;
import java.io.Serializable;

@Table(name = "MachineInfo")
@Component
public class Machineinfo implements Serializable {
    private String owner;

    private String type;

    private String series;

    private String price;

    private String mileageFee;

    private String notes;


    private String scope;

    private static final long serialVersionUID = 1L;

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner == null ? null : owner.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series == null ? null : series.trim();
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price == null ? null : price.trim();
    }

    public String getMileageFee() {
        return mileageFee;
    }

    public void setMileageFee(String mileageFee) {
        this.mileageFee = mileageFee == null ? null : mileageFee.trim();
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes == null ? null : notes.trim();
    }







    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope == null ? null : scope.trim();
    }

    @Override
    public String toString(){
        return "拥有者是"+owner+"型号是"+series+"农机类型是"+type;
    }
}