package com.example.demo.Provider;

import com.alibaba.fastjson.JSON;
import com.example.demo.dto.AccesstokenDTO;
import com.example.demo.dto.GithubUser;
import okhttp3.*;
import org.springframework.stereotype.Component;

import javax.net.ssl.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;

/**
 * GitHub 提供者
 * 用于处理 GitHub OAuth 认证，获取访问令牌和用户信息
 */
@Component
public class GithubProvider {
    /**
     * 获取 GitHub 访问令牌
     * @param accesstokenDTO 访问令牌 DTO 对象，包含客户端 ID、客户端密钥、授权码等信息
     * @return 访问令牌
     * @throws IOException IO 异常
     */
    public String getAccessToken(AccesstokenDTO accesstokenDTO) throws IOException {
        // 设置媒体类型为 JSON
        MediaType mediaType = MediaType.parse("application/json;charset=utf-8");

        // 创建信任所有 SSL 证书的 OkHttpClient
        OkHttpClient client = getUnsafeOkHttpClient();
        // 创建请求体，将 accesstokenDTO 转换为 JSON 字符串
        RequestBody body = RequestBody.create(mediaType, JSON.toJSONString(accesstokenDTO));
        // 创建请求对象，设置 URL、请求方法和请求体
        Request request = new Request.Builder()
                .url("https://github.com/login/oauth/access_token")
                .post(body)
                .build();
        // 执行请求
        try (Response response = client.newCall(request).execute()) {
            // 获取响应体
            String string = response.body().string();
            // 解析响应，提取访问令牌
            String token=string.split("&")[0].split("=")[1];
            return token;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 获取 GitHub 用户信息
     * @param accessToken 访问令牌
     * @return GitHub 用户信息对象
     */
    public GithubUser getUser(String accessToken) {
        // 创建信任所有 SSL 证书的 OkHttpClient
        OkHttpClient client = getUnsafeOkHttpClient();
        // 创建请求对象，设置 URL 和 Authorization 头
        Request request = new Request.Builder()
                .url("https://api.github.com/user")
                .header("Authorization", "token " + accessToken)
                .build();
        try {
            // 执行请求
            Response response = client.newCall(request).execute();
            // 获取响应体
            String string = response.body().string();
            // 解析响应，将 JSON 字符串转换为 GithubUser 对象
            GithubUser githubUser=JSON.parseObject(string, (Type) GithubUser.class);
            return githubUser;
        } catch (IOException ignored) {
        }
        return null;
    }

    /**
     * 创建信任所有 SSL 证书的 OkHttpClient
     * 用于解决 SSL 证书验证失败的问题
     * @return 信任所有 SSL 证书的 OkHttpClient
     */
    private OkHttpClient getUnsafeOkHttpClient() {
        try {
            // 创建信任所有证书的 TrustManager
            final TrustManager[] trustAllCerts = new TrustManager[]{
                    new X509TrustManager() {
                        @Override
                        public void checkClientTrusted(X509Certificate[] chain, String authType) {}
                        @Override
                        public void checkServerTrusted(X509Certificate[] chain, String authType) {}
                        @Override
                        public X509Certificate[] getAcceptedIssuers() {
                            return new X509Certificate[]{};
                        }
                    }
            };
            // 初始化 SSLContext
            final SSLContext sslContext = SSLContext.getInstance("SSL");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
            // 获取 SSLSocketFactory
            final SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
            // 创建 OkHttpClient.Builder
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            // 设置 SSLSocketFactory 和 hostnameVerifier
            builder.sslSocketFactory(sslSocketFactory, (X509TrustManager) trustAllCerts[0]);
            builder.hostnameVerifier((hostname, session) -> true);
            // 构建并返回 OkHttpClient
            return builder.build();
        } catch (NoSuchAlgorithmException | KeyManagementException e) {
            throw new RuntimeException(e);
        }
    }

}
