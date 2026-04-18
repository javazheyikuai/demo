package com.example.demo.mapper;

import com.example.demo.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口
 * 用于处理用户相关的数据库操作
 */
@Mapper // 标记为 MyBatis Mapper 接口
public interface UserMapper {
    /**
     * 插入用户信息
     * @param user 用户对象，包含用户名称、GitHub 账号 ID、令牌、创建时间和修改时间
     */
    @Insert("insert into t_user(name,account_id,token,gmt_create,gmt_modified) values (#{name},#{accountId},#{token},#{gmtCreate},#{gmtModified})")
    void insert(User user);
}
