package com.lauluna.labolinker.analysis;

import java.util.ArrayList;
import java.util.Date;

public class Sample {
    private int number;
    private String name;
    private Date date;
    private ArrayList<Practice> practices;

    /**
     * Class constructor
     * @param number
     * @param name
     * @param date
     */
    public Sample(int number, String name, Date date){
        this.number = number;
        this.name = name;
        this.date = date;
        this.practices = new ArrayList<>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setPractices(ArrayList<Practice> practices) {
        this.practices = practices;
    }

    public void addPractice(Practice p) {
        this.practices.add(p);
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public static void main(String[] args) {
        System.out.println("hello");
    }
}
