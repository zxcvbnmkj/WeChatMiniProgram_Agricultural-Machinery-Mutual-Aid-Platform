package com.machine.platform1.mapper;

import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.entity.Workinfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WorkinfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Workinfo record);

    int insertSelective(Workinfo record);

    Workinfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Workinfo record);

    int updateByPrimaryKey(Workinfo record);

    List<Workinfo> findByPage(@Param("pageNum")Integer pageNum, @Param("pageSize")Integer pageSize);
    List<Workinfo> search(@Param("userInput")String userInput);
    List<Workinfo> mySubmitWork(@Param("userName")String userName);
    int ListSum();
}