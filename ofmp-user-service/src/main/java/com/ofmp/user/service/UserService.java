package com.ofmp.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ofmp.user.entity.User;

public interface UserService extends IService<User> {

    User getById(Long id);
}
