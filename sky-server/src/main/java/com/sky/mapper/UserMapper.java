package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

@Mapper
public interface UserMapper {

    /**
     * 根据openid查询用户信息
     * @param openid 微信用户唯一标识
     * @return User
     */
    @Select("select * from user where openid = #{openid}")
    User getByOpenid(String openid);


    void insert(User user);

    /**
     * 根据id查询用户信息
     * @param userId 用户id
     * @return User
     */
    @Select("select * from user where id = #{userId}")
    User getById(Long userId);

    /**
     * 用户统计 统计指定时间区间内的新增用户数量
     * @param map
     * @return
     */
    Integer countByMap(Map map);
}
