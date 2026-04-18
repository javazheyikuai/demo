package com.example.demo.dto;

import lombok.Getter;

/**
 * GitHub 用户信息 DTO 类
 * 用于解析 GitHub API 返回的 JSON 数据
 */
@Getter
public class GithubUser {
    /**
     * GitHub 用户名
     */
    private String name;
    
    /**
     * GitHub 用户 ID
     */
    private Long id;
    
    /**
     * GitHub 用户个人简介
     */
    private String bio;

    /**
     * 获取 GitHub 用户个人简介
     * @return GitHub 用户个人简介
     */
    public String getBio() {
        return bio;
    }

    /**
     * 获取 GitHub 用户 ID
     * @return GitHub 用户 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 获取 GitHub 用户名
     * @return GitHub 用户名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置 GitHub 用户名
     * @param name GitHub 用户名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 设置 GitHub 用户 ID
     * @param id GitHub 用户 ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 设置 GitHub 用户个人简介
     * @param bio GitHub 用户个人简介
     */
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    /**
     * 重写 toString 方法，用于打印对象信息
     * @return 对象字符串表示
     */
    @Override
    public String toString() {
        return "GithubUser [name=" + name + ", id=" + id + ", bio=" + bio + "]";
    }
}
