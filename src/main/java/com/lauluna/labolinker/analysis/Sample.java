package com.lauluna.labolinker.analysis;

import java.util.ArrayList;

public class Sample {
    private int number;
    private String name;
    private ArrayList<Practice> practices;

    public Sample(int number, String name){
        this.number = number;
        this.name = name;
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

    public static void main(String[] args) {
        System.out.println("hello");
    }
}
