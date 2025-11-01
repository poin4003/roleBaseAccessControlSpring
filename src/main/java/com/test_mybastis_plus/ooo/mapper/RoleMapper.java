package com.test_mybastis_plus.ooo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.test_mybastis_plus.ooo.entity.ShopeePermission;
import com.test_mybastis_plus.ooo.entity.ShopeeRole;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

@Mapper
public interface RoleMapper extends BaseMapper<ShopeeRole> {
    @Select("SELECT m.* FROM shopee_permission m " +
            "JOIN shopee_role_permission rm ON m.permission_id = rm.permission_id " +
            "WHERE rm.role_id = #{roleId}")    
    List<ShopeePermission> selectPermissionByRoleId(Long roleId);
}
