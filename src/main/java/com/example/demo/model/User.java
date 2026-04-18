package com.example.demo.model;

/**
 * 用户实体类
 * 映射数据库中的 t_user 表
 */
public class User {
    /**
     * 用户 ID，自增主键
     */
    private int id;
    
    /**
     * 用户名称
     */
    private String name;
    
    /**
     * GitHub 账号 ID
     */
    private String accountId;
    
    /**
     * 用户令牌，用于登录状态管理
     */
    private String token;
    
    /**
     * 创建时间，时间戳格式
     */
    private Long gmtCreate;
    
    /**
     * 修改时间，时间戳格式
     */
    private Long gmtModified;

    /**
     * 获取用户 ID
     * @return 用户 ID
     */
    public int getId() {
        return id;
    }

    /**
     * 设置用户 ID
     * @param id 用户 ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 获取用户名称
     * @return 用户名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置用户名称
     * @param name 用户名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取 GitHub 账号 ID
     * @return GitHub 账号 ID
     */
    public String getAccountId() {
        return accountId;
    }

    /**
     * 设置 GitHub 账号 ID
     * @param accountId GitHub 账号 ID
     */
    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    /**
     * 获取用户令牌
     * @return 用户令牌
     */
    public String getToken() {
        return token;
    }

    /**
     * 设置用户令牌
     * @param token 用户令牌
     */
    public void setToken(String token) {
        this.token = token;
    }

    /**
     * 获取创建时间
     * @return 创建时间
     */
    public Long getGmtCreate() {
        return gmtCreate;
    }

    /**
     * 设置创建时间
     * @param gmtCreate 创建时间
     */
    public void setGmtCreate(Long gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    /**
     * 获取修改时间
     * @return 修改时间
     */
    public Long getGmtModified() {
        return gmtModified;
    }

    /**
     * 设置修改时间
     * @param gmtModified 修改时间
     */
    public void setGmtModified(Long gmtModified) {
        this.gmtModified = gmtModified;
    }
}
