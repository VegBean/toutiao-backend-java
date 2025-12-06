package com.vegbean.mytoutiao.service.impl;

import com.vegbean.mytoutiao.dto.UserLoginDTO;
import com.vegbean.mytoutiao.dto.UserRegisterDTO;
import com.vegbean.mytoutiao.dto.UserUpdateDTO;
import com.vegbean.mytoutiao.entity.User;
import com.vegbean.mytoutiao.mapper.UserMapper;
import com.vegbean.mytoutiao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    
    @Override
    public User register(UserRegisterDTO registerDTO) {
        // 检查用户名是否已存在
        User existingUser = userMapper.selectByUsername(registerDTO.getUsername());
        if (existingUser != null) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 创建新用户
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        // 对密码进行MD5加密
        user.setPassword(DigestUtils.md5DigestAsHex(registerDTO.getPassword().getBytes()));
        user.setAvatar(""); // 默认头像为空
        user.setStatus(1); // 默认状态为正常
        
        // 插入用户
        userMapper.insert(user);
        return user;
    }
    
    @Override
    public User login(UserLoginDTO loginDTO) {
        // 根据用户名查询用户
        User user = userMapper.selectByUsername(loginDTO.getUsername());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 验证密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(loginDTO.getPassword().getBytes());
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        
        // 检查用户状态
        if (user.getStatus() == 0) {
            throw new RuntimeException("用户已被禁用");
        }
        
        return user;
    }
    
    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }
    
    @Override
    public User getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
    
    @Override
    public User updateUser(Long userId, UserUpdateDTO updateDTO) {
        // 检查用户是否存在
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 如果要更新用户名，检查是否已被其他用户使用
        if (updateDTO.getUsername() != null && !updateDTO.getUsername().isEmpty()) {
            User existingUser = userMapper.selectByUsername(updateDTO.getUsername());
            if (existingUser != null && !existingUser.getId().equals(userId)) {
                throw new RuntimeException("用户名已被使用");
            }
            user.setUsername(updateDTO.getUsername());
        }
        
        // 更新头像
        if (updateDTO.getAvatar() != null) {
            user.setAvatar(updateDTO.getAvatar());
        }
        
        // 执行更新
        userMapper.updateById(user);
        
        // 返回更新后的用户信息
        return userMapper.selectById(userId);
    }
}
