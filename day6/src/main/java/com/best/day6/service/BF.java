package com.best.day6.service;

public class BF {


    public static void main(String[] args) {
        BF bf = new BF();

        bf.init();
    }

    public void init() {
        FPVService service = new FPVService("Y");
        FPVService2 service2 = new FPVService2();
        FPVService3 service3 = new FPVService3();

//        getFPV(service);
//
//        getFPV(service2);


        getFPV(service);


    }

    private void getFPV(FPV fpv) {

        String temp = fpv.initFC();

        System.out.println(temp);
    }
}
