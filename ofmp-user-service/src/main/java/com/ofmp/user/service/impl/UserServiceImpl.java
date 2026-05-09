package com.ofmp.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ofmp.common.exception.BusinessException;
import com.ofmp.common.result.ResultCode;
import com.ofmp.user.entity.User;
import com.ofmp.user.mapper.UserMapper;
import com.ofmp.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getById(Long id) {
        User user = super.getById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }
        return user;
    }
}
