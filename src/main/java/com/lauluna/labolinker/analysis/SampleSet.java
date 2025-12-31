package com.lauluna.labolinker.analysis;

import com.lauluna.labolinker.fileHandlers.RES_Reader;
import com.lauluna.labolinker.utilities.Paths;

import java.util.Date;
import java.util.LinkedList;

public class SampleSet {
    private int id;
    private Date date;
    private LinkedList<Sample> samples;

    public SampleSet(int id, Date date){
        this.id = id;
        this.date = date;
        this.samples = new LinkedList<>();
    }

    private void importFromRES(String resPath){
        RES_Reader resReader = new RES_Reader(resPath);

    }
}
