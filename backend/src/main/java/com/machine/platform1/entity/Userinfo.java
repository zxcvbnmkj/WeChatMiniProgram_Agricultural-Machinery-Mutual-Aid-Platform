package com.machine.platform1.entity;

import org.springframework.stereotype.Component;

import javax.persistence.Table;
import java.io.Serializable;
@Table(name = "UserInfo")
@Component
public class Userinfo implements Serializable {

    private String nickName;

    private String avatarUrl;

    private String phone;

    private String pos;

    private static final long serialVersionUID = 1L;



    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName == null ? null : nickName.trim();
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl == null ? null : avatarUrl.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim();
    }

    public String getPos() {
        return pos;
    }

    public void setPos(String pos) {
        this.pos = pos == null ? null : pos.trim();
    }
}