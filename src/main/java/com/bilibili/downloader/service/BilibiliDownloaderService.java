package com.bilibili.downloader.service;

import org.springframework.stereotype.Service;

@Service
public class BilibiliDownloaderService {

    public String downloadVideo(String url) throws Exception {
        com.bilibili.downloader.BilibiliDownloader downloader = new com.bilibili.downloader.BilibiliDownloader();
        downloader.downloadVideo(url);
        return "下载成功";
    }
}
