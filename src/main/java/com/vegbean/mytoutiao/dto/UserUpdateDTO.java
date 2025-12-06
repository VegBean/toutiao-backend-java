package com.vegbean.mytoutiao.dto;

import lombok.Data;

/**
 * 用户更新请求DTO
 */
@Data
public class UserUpdateDTO {
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 头像地址
     */
    private String avatar;
}