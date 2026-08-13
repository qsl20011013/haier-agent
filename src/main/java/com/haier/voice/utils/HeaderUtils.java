package com.haier.voice.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.DigestUtils;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 生成各类接口请求的http header
 * Created by lishicheng on 2024/7/9
 */
public final class HeaderUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(HeaderUtils.class);

    /**
     * 海极网接口所需要的签名方法
     * @param appId
     * @param appKey
     * @param timestamp
     * @param body
     * @param url
     * @return
     * @author lishicheng
     */
    public static String getSign(String appId, String appKey, String timestamp, String body, String url) throws MalformedURLException {
        // 获取签名算法所需的内容
        URL urlObj = new URL(url);
        url = urlObj.getPath();
        appKey = appKey.trim();
        appKey = appKey.replaceAll("\"", "");
        if (body != null) {
            body = body.trim();
        }
        if (!org.springframework.util.StringUtils.isEmpty(body)) {
            body = body.replaceAll(" ", "");
            body = body.replaceAll("\t", "");
            body = body.replaceAll("\r", "");
            body = body.replaceAll("\n", "");
        }
        // 拼接签名算法所需的内容
        StringBuilder sb = new StringBuilder();
        sb.append(url).append(body).append(appId).append(appKey).append(timestamp);
        // 根据 SHA-256 加密算法对内容进行加密
        MessageDigest md;
        byte[] bytes = null;
        try {
            md = MessageDigest.getInstance("SHA-256");
            bytes = md.digest(sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            LOGGER.info("获取签名计算的签名值时出现异常：", e);
        }
        // 返回加密结果
        assert bytes != null;
        return binaryToHexString(bytes);
    }

    /**
     * 将二进制转换为十六进制字符输出
     *
     * @param bytes byte数组
     * @return java.lang.String
     **/
    private static String binaryToHexString(byte[] bytes) {
        StringBuilder hex = new StringBuilder();
        String hexStr = "0123456789abcdef";
        for (byte aByte : bytes) {
            hex.append(hexStr.charAt((aByte & 0xF0) >> 4));
            hex.append(hexStr.charAt(aByte & 0x0F));
        }
        return hex.toString();
    }

    /** SHA-256加密
     * @param data 待加密数据
     * @return byte[] 消息摘要
     * @throws Exception
     */
    public static byte[] encodeSHA256(byte[] data) throws NoSuchAlgorithmException {
        // 初始化MessageDigest
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        // 执行消息摘要
        return md.digest(data);
    }

    /**
     * 获取洗涤内部的云云校验头部信息
     *
     * @param systemId  systemId
     * @param systemKey systemKey
     * @return org.springframework.http.HttpHeaders
     * @author lishicheng
     * @date 2024/07/04 4:35 下午
     **/
    public static HttpHeaders acquireWasherHttpHeaders(String systemId, String systemKey) {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 时间戳
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 加密值sign
        String key = timestamp + systemKey;
        String sign = DigestUtils.md5DigestAsHex(key.getBytes());
        // 组装头部
        Map<String, String> headers = new HashMap<>(16);
        headers.put("Access-Source", "cloudAuthentication");
        headers.put("Content-Type", "application/json");
        headers.put("systemId", systemId);
        headers.put("timestamp", timestamp);
        headers.put("sign", sign);
        // 返回头部信息
        httpHeaders.setAll(headers);
        httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

    /**
     * 获取洗涤内部的云云校验头部信息(旧的)
     *
     * @param url       请求地址
     * @param body      请求体
     * @param systemId  systemId
     * @param systemKey systemKey
     * @return org.springframework.http.HttpHeaders
     * @author lishicheng
     * @date 2024/07/04 5:03 下午
     **/
    public static HttpHeaders acquireWasherHttpHeaders(String url, String body, String systemId, String systemKey) throws Exception {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 时间戳
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 组装header
        Map<String, String> headers = new HashMap<>(16);
        headers.put("Accept", "*/*");
        headers.put("Content-type", "application/json");
        headers.put("appId", systemId);
        headers.put("timestamp", timestamp);
        String sign = getSign(systemId, systemKey, timestamp, body, url);
        headers.put("sign", sign);
        // 返回头部信息
        httpHeaders.setAll(headers);
        return httpHeaders;
    }

    /**
     * 获取优家请求头部(需验证token和clientId一致性)
     *
     * @param url         请求地址
     * @param body        请求体
     * @param systemId    systemId
     * @param systemKey   systemKey
     * @param accessToken 优家token
     * @param clientId    clientId
     * @return org.springframework.http.HttpHeaders
     * @author lishicheng
     * @date 2024/07/04 5:01 下午
     **/
    public static HttpHeaders acquireUhomeHttpHeaders(String url, String body, String systemId, String systemKey, String accessToken, String clientId) throws Exception {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 时间戳
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 组装header
        Map<String, String> headers = new HashMap<>(16);
        headers.put("appVersion", "20190212001");
        headers.put("appId", systemId);
        headers.put("sequenceId", timestamp + "0001");
        headers.put("clientId", clientId);
        headers.put("language", "zh-cn");
        headers.put("timezone", "+8");
        headers.put("timestamp", timestamp);
        headers.put("Content-Encoding", "utf-8");
        headers.put("Content-type", "application/json");
        headers.put("accessToken", accessToken);
        String sign = getSign(systemId, systemKey, timestamp, body, url);
        headers.put("sign", sign);
        // 返回头部信息
        httpHeaders.setAll(headers);
        httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

    /**
     * 获取大数据请求头部
     *
     * @param url         请求地址
     * @param body        请求体
     * @param systemId    systemId
     * @param systemKey   systemKey
     * @param accessToken 大数据token
     * @return org.springframework.http.HttpHeaders
     * @author lishicheng
     * @date 2024/07/04 5:01 下午
     **/
    public static HttpHeaders acquireBigDataHttpHeaders(String url, String body, String systemId, String systemKey, String accessToken) throws Exception {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 时间戳
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 组装header
        Map<String, String> headers = new HashMap<>(16);
        headers.put("appId", systemId);
        headers.put("timestamp", timestamp);
        headers.put("Content-Encoding", "utf-8");
        headers.put("Content-type", "application/json");
        headers.put("Access-User-Token", accessToken);
        String sign = getSign(systemId, systemKey, timestamp, body, url);
        headers.put("sign", sign);
        // 返回头部信息
        httpHeaders.setAll(headers);
        httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

    /**
     * ai-access header
     * @param systemId
     * @param systemKey
     * @param accessToken
     * @param clientId
     * @return
     * @throws Exception
     */
    public static HttpHeaders acquireAIAccessHttpHeaders(String systemId, String systemKey, String accessToken, String clientId, String deviceId, String appVersion) throws Exception {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 时间戳
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 组装header
        Map<String, String> headers = new HashMap<>(16);
        headers.put("appId", systemId);
        headers.put("clientId", clientId);
        headers.put("deviceId", deviceId);
        headers.put("sequenceId", timestamp + "0001");
        headers.put("accessToken", accessToken);
        headers.put("timestamp", timestamp);
        headers.put("appVersion", appVersion);
        headers.put("language", "zh-cn");
        headers.put("timezone", "8");
        headers.put("Content-type", "application/json");
        headers.put("Content-Encoding", "utf-8");
        String data = systemKey+clientId+timestamp;
        String sign = binaryToHexString(encodeSHA256(data.getBytes())).substring(16, 48);
        headers.put("sign", sign);
        // 返回头部信息
        httpHeaders.setAll(headers);
        httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

    /**
     * 洗衣机主控智慧洗的请求header
     * @param systemId
     * @param systemKey
     * @return org.springframework.http.HttpHeaders
     * @author lishicheng
     * @date 2024/8/19 9:19
     */
    public static HttpHeaders acquireVoiceHttpHeaders(String systemId, String systemKey) {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 时间戳
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 加密值sign
        String key = timestamp + systemKey;
        String sign = DigestUtils.md5DigestAsHex(key.getBytes());
        // 组装头部
        Map<String, String> headers = new HashMap<>(16);
        headers.put("filterType", "sign");
        headers.put("Access-Source", "cloudAuthentication");
        headers.put("Content-Type", "application/json;charset=UTF-8");
        headers.put("systemId", systemId);
        headers.put("timestamp", timestamp);
        headers.put("sign", sign);
        // 返回头部信息
        httpHeaders.setAll(headers);
        httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

    /**
     * 使用accessToken的方式访问智慧洗或者智能体
     * @param accessToken
     * @param clientId
     * @return org.springframework.http.HttpHeaders
     * @author lishicheng
     * @date 2025/8/6 10:07
     */
    public static HttpHeaders acquireVoice2HttpHeaders(String accessToken, String clientId) {
        // 初始化头部对象
        HttpHeaders httpHeaders = new HttpHeaders();
        // 组装头部
        Map<String, String> headers = new HashMap<>(16);
        headers.put("accessToken", accessToken);
        headers.put("Content-Type", "application/json;charset=UTF-8");
        headers.put("clientId", clientId);
        // 返回头部信息
        httpHeaders.setAll(headers);
        httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

}
