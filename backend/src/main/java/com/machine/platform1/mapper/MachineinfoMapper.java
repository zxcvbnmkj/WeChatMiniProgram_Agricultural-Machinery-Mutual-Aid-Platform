package com.machine.platform1.mapper;

import com.machine.platform1.entity.Adminlogin;
import com.machine.platform1.entity.Machineinfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MachineinfoMapper {
    int insert(Machineinfo record);
    int insertSelective(Machineinfo record);

    List<Machineinfo> findAll();
    List<Machineinfo> findByPage(@Param("pageNum")Integer pageNum,@Param("pageSize")Integer pageSize);
    List<Machineinfo> search(@Param("userInput")String userInput);
    List<Machineinfo> mySubmitMachine(@Param("userName")String userName);
}