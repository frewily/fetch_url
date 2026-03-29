package com.bilibili.downloader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bilibili视频下载工具");
        System.out.println("==================");
        System.out.print("请输入B站视频URL: ");
        String url = scanner.nextLine().trim();
        
        try {
            BilibiliDownloader downloader = new BilibiliDownloader();
            downloader.downloadVideo(url);
        } catch (Exception e) {
            System.err.println("下载失败: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}