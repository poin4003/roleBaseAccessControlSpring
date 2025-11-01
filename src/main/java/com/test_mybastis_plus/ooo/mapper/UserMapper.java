package com.test_mybastis_plus.ooo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Many;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import com.test_mybastis_plus.ooo.entity.ShopeeRole;
import com.test_mybastis_plus.ooo.entity.ShopeeUser;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

@Mapper
public interface UserMapper extends BaseMapper<ShopeeUser> {
    @Select("SELECT r.* FROM shopee_role r " +
            "JOIN shopee_user_role ur ON r.role_id = ur.role_id " +
            "WHERE ur.user_id = #{userId}")
    @Results({
        @Result(property = "roleId", column = "role_id"),
        @Result(property = "permission", column = "role_id",
            many = @Many(select = "com.test_mybastis_plus.ooo.mapper.RoleMapper.selectPermissionByRoleId"))
    })
    List<ShopeeRole> selectRolesByUserId(Long userId);
}
