package com.best.day6.service;

import com.best.day6.dto.FCValidator;
import com.best.day6.dto.Video;
import com.best.day6.repository.Day8Repository;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Service
public class Day6Service {


    public String getValue() {
        return "Hello World!";
    }


    public Video getVideo() {

        Video video = new Video();
        video.setName("大美山河");
        video.setDate("2025-10-18");
        video.setSize("100M");
        video.setType("MP4");

        return video;
    }

    public List<Video> getVideos() {

        List<Video> list = new ArrayList<>();

        Video video = new Video();
        video.setName("大美山河");
        video.setDate("2025-10-18");
        video.setSize("100M");
        video.setType("MP4");

        Video video2 = new Video();
        video2.setName("大美山河");
        video2.setDate("2025-10-18");
        video2.setSize("100M");
        video2.setType("MP4");



        list.add(video);
        list.add(video2); //==判断是不是等于
        for(int i = 0; i<list.size();i++) {
            if(i == 1) {
                Video v = list.get(i);
                v.setName("鸡你太美");
            }
        }
        return list;
    }
    public Video updateVideo(Video v) {


        FCValidator fcValidator = new FCValidator("100/M/s","45","battery");

        Video video = new Video();
        video.setName("大美山河");
        video.setDate("2025-10-18");
        video.setSize("100M");
        video.setType("MP4");

        System.out.println(video.toString());

        video.setName(v.getName());
        video.setType(v.getType());
        video.setDate(String.valueOf(LocalDate.now()));
        return video;

    }

    public String add(Video video) {
        try {
            Day8Repository.list.add(video);
            return "成功";
        } catch (Exception e){
            throw new RuntimeException("失败");
        }


    }

    public String addVideos(List<Video> videos) {
        Day8Repository.list.addAll(videos);
        return "成功";
    }

    public String add2(String name) {
        Video video = new Video();
        video.setName(name);
        Day8Repository.list.add(video);
        return  "success";
    }






}
