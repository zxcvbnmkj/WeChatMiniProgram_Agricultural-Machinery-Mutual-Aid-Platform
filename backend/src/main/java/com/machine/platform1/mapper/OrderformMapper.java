package com.machine.platform1.mapper;

import com.machine.platform1.entity.IS;
import com.machine.platform1.entity.Orderform;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderformMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Orderform record);

    int insertSelective(Orderform record);

    List<Orderform> selectByOwnerName(@Param("machineOwner")String machineOwner);

    List<Orderform> informPublisher(@Param("workPublisher")String workPublisher);

    List<Orderform> IScompleted(@Param("workPublisher")String workPublisher);

    List<Orderform> selectByID(@Param("userInputID")String userInputID);

    int updateByPrimaryKeySelective(Orderform record);

    int updateByPrimaryKey(Orderform record);

    void changeStatus(@Param("id")Integer id,@Param("status")String status);

    int getID();

    List<Orderform> myOrder(@Param("userName")String userName);


}