package com.test_mybastis_plus.ooo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.test_mybastis_plus.ooo.entity.ShopeePermission;

public interface PermissionMapper extends BaseMapper<ShopeePermission>{
    @Select("SELECT DISTINCT m.* FROM shopee_permission m " +
            "JOIN shopee_permission rm ON m.permission_id = rm.permission_id " +
            "JOIN shopee_user_role ur ON rm.role_id = ur.role_id " +
            "WHERE ur.user_id = #{user_id}")
    List<ShopeePermission> selectByUserId(Long userId);
}
