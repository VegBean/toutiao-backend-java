package com.vegbean.mytoutiao.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.vegbean.mytoutiao.common.Result;
import com.vegbean.mytoutiao.dto.UserLoginDTO;
import com.vegbean.mytoutiao.dto.UserRegisterDTO;
import com.vegbean.mytoutiao.dto.UserUpdateDTO;
import com.vegbean.mytoutiao.entity.User;
import com.vegbean.mytoutiao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    
    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody UserRegisterDTO registerDTO) {
        try {
            User user = userService.register(registerDTO);
            return Result.success(user);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody UserLoginDTO loginDTO) {
        try {
            User user = userService.login(loginDTO);
            // 使用SaToken进行会话登录
            StpUtil.login(user.getId());
            return Result.success(user);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 用户退出
     */
    @PostMapping("/logout")
    public Result logout() {
        // 使用SaToken进行会话注销
        StpUtil.logout();
        return Result.success("退出成功");
    }
    
    /**
     * 获取当前登录用户信息
     */
    @GetMapping("/info")
    public Result getCurrentUser() {
        // 检查是否已登录
        if (!StpUtil.isLogin()) {
            return Result.fail(401, "用户未登录");
        }
        
        // 获取当前登录用户ID
        Long userId = Long.valueOf(StpUtil.getLoginId().toString());
        User user = userService.getUserById(userId);
        if (user == null) {
            return Result.fail(404, "用户不存在");
        }
        return Result.success(user);
    }
    
    /**
     * 更新用户信息
     * 只能更新自己的信息
     */
    @PutMapping("/profile")
    public Result updateUserProfile(@RequestBody UserUpdateDTO updateDTO) {
        try {
            // 检查是否已登录
            if (!StpUtil.isLogin()) {
                return Result.fail(401, "用户未登录");
            }
            
            // 获取当前登录用户ID
            Long userId = Long.valueOf(StpUtil.getLoginId().toString());
            
            // 调用服务层更新用户信息
            User updatedUser = userService.updateUser(userId, updateDTO);
            
            return Result.success(updatedUser);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 根据用户ID获取用户名
     */
    @GetMapping("/{id}/username")
    public Result getUsernameById(@PathVariable("id") Long id) {
        try {
            User user = userService.getUserById(id);
            if (user == null) {
                return Result.fail(404, "用户不存在");
            }
            return Result.success(user.getUsername());
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
}
