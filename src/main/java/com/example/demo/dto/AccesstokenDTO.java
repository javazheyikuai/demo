package com.example.demo.dto;

import lombok.Data;

/**
 * 访问令牌 DTO 类
 * 用于封装获取 GitHub 访问令牌所需的参数
 */
@Data
public class AccesstokenDTO {
    /**
     * GitHub 应用客户端 ID
     */
    private String client_id;
    
    /**
     * GitHub 应用客户端密钥
     */
    private String client_secret;
    
    /**
     * 授权码
     */
    private String code;
    
    /**
     * 回调地址
     */
    private String redirect_uri;
    
    /**
     * 状态参数，用于防止 CSRF 攻击
     */
    private String state;
    
    /**
     * 代码验证器，用于增强安全性
     */
    private String code_verifier;

    /**
     * 获取 GitHub 应用客户端 ID
     * @return GitHub 应用客户端 ID
     */
    public String getClient_id() {
        return client_id;
    }

    /**
     * 设置 GitHub 应用客户端 ID
     * @param client_id GitHub 应用客户端 ID
     */
    public void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    /**
     * 获取 GitHub 应用客户端密钥
     * @return GitHub 应用客户端密钥
     */
    public String getClient_secret() {
        return client_secret;
    }

    /**
     * 设置 GitHub 应用客户端密钥
     * @param client_secret GitHub 应用客户端密钥
     */
    public void setClient_secret(String client_secret) {
        this.client_secret = client_secret;
    }

    /**
     * 获取授权码
     * @return 授权码
     */
    public String getCode() {
        return code;
    }

    /**
     * 设置授权码
     * @param code 授权码
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * 获取回调地址
     * @return 回调地址
     */
    public String getRedirect_uri() {
        return redirect_uri;
    }

    /**
     * 设置回调地址
     * @param redirect_uri 回调地址
     */
    public void setRedirect_uri(String redirect_uri) {
        this.redirect_uri = redirect_uri;
    }

    /**
     * 获取状态参数
     * @return 状态参数
     */
    public String getState() {
        return state;
    }

    /**
     * 设置状态参数
     * @param state 状态参数
     */
    public void setState(String state) {
        this.state = state;
    }

    /**
     * 获取代码验证器
     * @return 代码验证器
     */
    public String getCode_verifier() {
        return code_verifier;
    }

    /**
     * 设置代码验证器
     * @param code_verifier 代码验证器
     */
    public void setCode_verifier(String code_verifier) {
        this.code_verifier = code_verifier;
    }
}
