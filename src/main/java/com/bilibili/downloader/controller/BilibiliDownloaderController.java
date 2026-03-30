package com.bilibili.downloader.controller;

import com.bilibili.downloader.service.BilibiliDownloaderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BilibiliDownloaderController {

    private final BilibiliDownloaderService downloaderService;

    public BilibiliDownloaderController(BilibiliDownloaderService downloaderService) {
        this.downloaderService = downloaderService;
    }

    @GetMapping("/download")
    public String downloadVideo(@RequestParam String url) {
        try {
            return downloaderService.downloadVideo(url);
        } catch (Exception e) {
            return "下载失败: " + e.getMessage();
        }
    }

    @GetMapping("/")
    public String hello() {
        return "B站视频下载工具 API";
    }
}
