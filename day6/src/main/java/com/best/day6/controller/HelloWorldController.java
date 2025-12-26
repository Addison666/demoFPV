package com.best.day6.controller;


import com.best.day6.dto.Video;
import com.best.day6.repository.Day8Repository;
import com.best.day6.service.Day6Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


@RestController//告诉框架这个需要被控
public class HelloWorldController {

    @Autowired
    Day6Service day6Service;


    @GetMapping("hello")//get协议
    public String hello(){
        return "Hello World!";
    }



    @GetMapping("list")
    public ArrayList<String> getList() {
        ArrayList<String> list = new ArrayList();
        list.add("FPV");
        list.add("B");
        list.add("LN-motor");

        return list;
    }


    @GetMapping("map")
    public String getValueByKey(@RequestParam String key){
        HashMap<String,String> map = new HashMap<>();
        map.put("fpv1","O3");
        map.put("fpv2","O4");
        map.put("fpv3","模拟");
        //666
        return map.get(key);
    }

    @GetMapping("get/value")
    public String getValue (){
        String value = day6Service.getValue();
        return value;
    }

    @GetMapping("video")
    public Video getVideo() {
       return day6Service.getVideo();
    }

    @GetMapping("videos")
    public List<Video> getVideos() {
        return day6Service.getVideos();
    }

    //{name:888; ...}
    //
    //
    @PostMapping("update")
    public Video update(@RequestBody Video video) {
       return day6Service.updateVideo(video);
    }
    //添加一条
    @PostMapping("add")
    public String add(@RequestBody Video video) {
        return day6Service.add(video);
    }
    //添加一群
    @PostMapping("add/videos")
    public String addVideos(@RequestBody List<Video> videos) {
        return day6Service.addVideos(videos);
    }

    @GetMapping("add2")
    public String add2(@RequestParam String name,@RequestParam String type) {
        return day6Service.add2(name);
    }


    @GetMapping("getVideo")
    public List<Video> getV () {
        return Day8Repository.list;
    }
    //@GetMapping 查
    //@PostMapping 增

    //@PutMapping 改
    //@DeleteMapping 删


//    [
//            {"name":"大美山河","date":"2025-10-18","size":"100M","type":"MP4"},
//            {"name":"无限进步","date":"2025-10-18","size":"300M","type":"MOV"},
//            {"name":"激情四射","date":"2022-10-30","size":"124M","type":"JPG"}
//    ]



}
