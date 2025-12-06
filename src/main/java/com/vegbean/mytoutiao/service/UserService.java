package com.vegbean.mytoutiao.service;

import com.vegbean.mytoutiao.dto.UserLoginDTO;
import com.vegbean.mytoutiao.dto.UserRegisterDTO;
import com.vegbean.mytoutiao.dto.UserUpdateDTO;
import com.vegbean.mytoutiao.entity.User;

/**
 * 用户服务接口
 */
public interface UserService {
    
    /**
     * 用户注册
     * @param registerDTO 注册信息
     * @return 用户对象
     */
    User register(UserRegisterDTO registerDTO);
    
    /**
     * 用户登录
     * @param loginDTO 登录信息
     * @return 用户对象
     */
    User login(UserLoginDTO loginDTO);
    
    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    User getUserById(Long id);
    
    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户对象
     */
    User getUserByUsername(String username);
    
    /**
     * 更新用户信息
     * @param userId 用户ID
     * @param updateDTO 更新信息
     * @return 更新后的用户对象
     */
    User updateUser(Long userId, UserUpdateDTO updateDTO);
}
