package com.lauluna.labolinker.analysis;

import java.time.LocalDate;
import java.util.ArrayList;

public class Sample {
    private int number;
    private String name;
    private LocalDate date;
    private ArrayList<Practice> practices;

    /**
     * Class constructor
     * @param number
     * @param name
     * @param date
     */
    public Sample(int number, String name, LocalDate date){
        this.number = number;
        this.name = name;
        this.date = date;
        this.practices = new ArrayList<>();
    }

    /**
     * Class constructor
     * @param number
     * @param name
     * @param date
     * @param samples
     */
    public Sample(int number, String name, LocalDate date, ArrayList<Sample> samples){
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

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public static void main(String[] args) {
        System.out.println("hello");
    }
}
