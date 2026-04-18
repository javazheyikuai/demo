package com.example.demo.controller;

import com.example.demo.Provider.GithubProvider;
import com.example.demo.dto.AccesstokenDTO;
import com.example.demo.dto.GithubUser;
import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.UUID;

/**
 * 授权控制器
 * 处理 GitHub OAuth 回调，获取令牌和用户信息，管理登录状态
 */
@PropertySource({"classpath:application.properties"}) // 加载应用配置文件
@Controller
public class AuthorizeController {
    /**
     * GitHub 提供者，用于获取访问令牌和用户信息
     */
    @Autowired
    private GithubProvider githubProvider;
    
    /**
     * GitHub 应用客户端 ID，从配置文件中读取
     */
    @Value("${github.client.id}")
    private String clientId;
    
    /**
     * GitHub 应用客户端密钥，从配置文件中读取
     */
    @Value("${github.client.secret}")
    private String clientSecret;
    
    /**
     * GitHub 回调地址，从配置文件中读取
     */
    @Value("${github.redirect.url}")
    private String redirectUri;
    
    /**
     * 用户Mapper，用于数据库操作
     */
    @Autowired
    private UserMapper userMapper;
    
    /**
     * GitHub OAuth 回调方法
     * @param code 授权码
     * @param state 状态参数，用于防止 CSRF 攻击
     * @param request HTTP 请求对象
     * @param response HTTP 响应对象
     * @return 重定向到首页
     * @throws IOException IO 异常
     */
    @GetMapping("/callback")
    public String callback(@RequestParam(name="code")String code,
                           @RequestParam(name="state")String state,
                           HttpServletRequest request,
                           HttpServletResponse response) throws IOException {
        try {
            // 创建访问令牌 DTO 对象
            AccesstokenDTO accesstokenDTO = new AccesstokenDTO();
            // 设置 GitHub 应用客户端 ID
            accesstokenDTO.setClient_id(clientId);
            // 设置 GitHub 应用客户端密钥
            accesstokenDTO.setClient_secret(clientSecret);
            // 设置授权码
            accesstokenDTO.setCode(code);
            // 设置回调地址
            accesstokenDTO.setRedirect_uri(redirectUri);
            // 设置状态参数
            accesstokenDTO.setState(state);
            
            // 获取访问令牌
            String accessToken = githubProvider.getAccessToken(accesstokenDTO);
            if (accessToken == null) {
                // 令牌获取失败，重定向到首页
                return "redirect:/";
            }
            
            // 获取 GitHub 用户信息
            GithubUser githubUser = githubProvider.getUser(accessToken);
            if( githubUser!= null) {
                // 创建用户对象
                User user = new User();
                // 生成唯一令牌
                String token=UUID.randomUUID().toString();
                // 设置用户令牌
                user.setToken(token);
                // 设置用户名称
                user.setName(githubUser.getName());
                // 设置 GitHub 用户 ID
                user.setAccountId(String.valueOf(githubUser.getId()));
                // 设置创建时间
                user.setGmtCreate(System.currentTimeMillis());
                // 设置修改时间
                user.setGmtModified(user.getGmtCreate());
                
                // 保存用户到数据库
                userMapper.insert(user);
                
                // 创建 cookie，存储令牌
                Cookie cookie = new Cookie("token", token);
                // 设置 cookie 路径
                cookie.setPath("/");
                // 设置 cookie 过期时间（30天）
                cookie.setMaxAge(60 * 60 * 24 * 30);
                // 添加 cookie 到响应
                response.addCookie(cookie);
                
                // 登录成功，将用户信息存储到 session
                request.getSession().setAttribute("user", user);
                
                // 重定向到首页
                return "redirect:/";
            }else{
                // 登录失败，重新登录
                return "redirect:/";
            }
        } catch (Exception e) {
            // 捕获所有异常，避免 500 错误
            e.printStackTrace();
            // 重定向到首页
            return "redirect:/";
        }
    }
}
