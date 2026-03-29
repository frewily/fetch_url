package com.bilibili.downloader;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BilibiliDownloader {
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";
    
    public void downloadVideo(String url) throws Exception {
        System.out.println("正在解析视频URL...");
        
        String bvid = extractBVid(url);
        if (bvid == null) {
            throw new Exception("无法从URL中提取BV号");
        }
        
        System.out.println("BV号: " + bvid);
        
        VideoInfo videoInfo = getVideoInfo(bvid);
        System.out.println("视频标题: " + videoInfo.getTitle());
        System.out.println("视频CID: " + videoInfo.getCid());
        
        String videoUrl = getVideoUrl(bvid, videoInfo.getCid());
        if (videoUrl == null) {
            throw new Exception("无法获取视频下载链接");
        }
        
        System.out.println("正在下载视频...");
        downloadFile(videoUrl, videoInfo.getTitle() + ".flv");
        
        System.out.println("下载完成！");
    }
    
    private String extractBVid(String url) {
        Pattern pattern = Pattern.compile("BV[a-zA-Z0-9]{10}");
        Matcher matcher = pattern.matcher(url);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }
    
    private VideoInfo getVideoInfo(String bvid) throws Exception {
        String apiUrl = "https://api.bilibili.com/x/web-interface/view?bvid=" + bvid;
        
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet(apiUrl);
        httpGet.setHeader("User-Agent", USER_AGENT);
        httpGet.setHeader("Referer", "https://www.bilibili.com/");
        
        try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
            HttpEntity entity = response.getEntity();
            String jsonStr = EntityUtils.toString(entity, "UTF-8");
            
            JSONObject json = JSON.parseObject(jsonStr);
            if (json.getInteger("code") != 0) {
                throw new Exception("获取视频信息失败: " + json.getString("message"));
            }
            
            JSONObject data = json.getJSONObject("data");
            String title = data.getString("title");
            
            JSONObject page = data.getJSONArray("pages").getJSONObject(0);
            long cid = page.getLong("cid");
            
            return new VideoInfo(title, cid);
        }
    }
    
    private String getVideoUrl(String bvid, long cid) throws Exception {
        String apiUrl = "https://api.bilibili.com/x/player/playurl?bvid=" + bvid + "&cid=" + cid + "&qn=80";
        
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet(apiUrl);
        httpGet.setHeader("User-Agent", USER_AGENT);
        httpGet.setHeader("Referer", "https://www.bilibili.com/video/" + bvid);
        
        try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
            HttpEntity entity = response.getEntity();
            String jsonStr = EntityUtils.toString(entity, "UTF-8");
            
            JSONObject json = JSON.parseObject(jsonStr);
            if (json.getInteger("code") != 0) {
                throw new Exception("获取视频下载链接失败: " + json.getString("message"));
            }
            
            JSONObject data = json.getJSONObject("data");
            JSONObject dash = data.getJSONObject("dash");
            
            if (dash != null) {
                JSONObject video = dash.getJSONArray("video").getJSONObject(0);
                return video.getString("baseUrl");
            } else {
                JSONObject durl = data.getJSONArray("durl").getJSONObject(0);
                return durl.getString("url");
            }
        }
    }
    
    private void downloadFile(String fileUrl, String savePath) throws Exception {
        URL url = new URL(fileUrl);
        java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
        conn.setRequestProperty("User-Agent", USER_AGENT);
        conn.setRequestProperty("Referer", "https://www.bilibili.com/");
        
        int contentLength = conn.getContentLength();
        System.out.println("文件大小: " + formatFileSize(contentLength));
        
        try (InputStream in = conn.getInputStream();
             OutputStream out = new FileOutputStream(savePath)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            int totalRead = 0;
            
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
                totalRead += bytesRead;
                
                if (contentLength > 0) {
                    int percent = (int) ((totalRead * 100.0) / contentLength);
                    System.out.print("\r下载进度: " + percent + "%");
                }
            }
            System.out.println();
        }
    }
    
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024 * 1024));
        }
    }
    
    private static class VideoInfo {
        private String title;
        private long cid;
        
        public VideoInfo(String title, long cid) {
            this.title = title;
            this.cid = cid;
        }
        
        public String getTitle() {
            return title;
        }
        
        public long getCid() {
            return cid;
        }
    }
}