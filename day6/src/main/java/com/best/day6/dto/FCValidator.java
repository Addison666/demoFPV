package com.best.day6.dto;

//飞控校验
public class FCValidator {

    //转速
    private String v;
    //陀螺仪水平姿态；
    private String gyro;
    //初始化OSD信息；
    private String OSD;

    private String version;


    public FCValidator(String v,String gyro, String OSD) {
        this.v = v;
        this.gyro = gyro;
        this.OSD = OSD;
        init();
    }


    public void init(){
        version = "F7";
    }
}
