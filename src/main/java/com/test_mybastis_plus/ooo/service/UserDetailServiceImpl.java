package com.test_mybastis_plus.ooo.service;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.test_mybastis_plus.ooo.entity.ShopeeRole;
import com.test_mybastis_plus.ooo.entity.ShopeeUser;
import com.test_mybastis_plus.ooo.mapper.UserMapper;

@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailsService {
    private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Get user info
        LambdaQueryWrapper<ShopeeUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ShopeeUser::getLoginName, username);
        ShopeeUser shopeeUser = userMapper.selectOne(queryWrapper);
        if (shopeeUser == null) {
            throw new UsernameNotFoundException("Not found" + username);
        }

        List<ShopeeRole> roles = userMapper.selectRolesByUserId(shopeeUser.getUserId());
       
        shopeeUser.setShopeeRoles(roles);

        return shopeeUser;
    }


}
