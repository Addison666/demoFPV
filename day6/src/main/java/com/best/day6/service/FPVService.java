package com.best.day6.service;

public class FPVService implements FPV{

    String key = "X";

    String value;

    public FPVService() {
    }

    public FPVService(String value) {
        this.value = value;
    }

    @Override
    public String initFC() {
        return name()+frame();
    }

    @Override
    public String name() {
        if(value != key) {
            throw new RuntimeException("不让用，充会员");
        }
        return "天剑";
    }

    @Override
    public String frame() {
        return "DC";
    }

    @Override
    public String FC() {
        return "?";
    }

    @Override
    public String ESC() {
        return "??";
    }
}
