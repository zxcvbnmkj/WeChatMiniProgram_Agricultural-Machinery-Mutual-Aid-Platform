package com.machine.platform1.mapper;

import com.machine.platform1.entity.Adminlogin;
import com.machine.platform1.entity.Userinfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserinfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Userinfo record);

    int insertSelective(Userinfo record);

    Userinfo selectByPrimaryKey(Integer id);

    int updateByNameKeySelective(Userinfo record);

    int updateByPrimaryKey(Userinfo record);

    Userinfo findByNickname(@Param("nickName")String nickName);
}