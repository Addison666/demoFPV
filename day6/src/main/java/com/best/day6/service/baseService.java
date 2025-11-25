package com.best.day6.service;


public abstract class baseService implements FPV {


    String battery;
    @Override
    public String initFC() {
        if(initBattery() == null) {
            battery = "6s";
        }
        else {
            battery = initBattery();
        }
        return battery;
    }

    abstract String initBattery();//hook
}
