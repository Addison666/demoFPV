package com.best.day6.service;

import java.math.BigDecimal;

import static java.sql.JDBCType.DECIMAL;

public class FPVService2 implements FPV{

    @Override
    public String initFC() {
        return name()+ frame()+ FC() + ESC();
    }

    @Override
    public String name() {
        return "Micro5";
    }

    @Override
    public String frame() {
        return "true X";
    }

    @Override
    public String FC() {
        return "?";
    }

    @Override
    public String ESC() {

        BigDecimal bigDecimal = new BigDecimal(10.8888);

        return "??";
    }
}
