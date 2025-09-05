package com.example.lonelytwitter;

import java.util.Date;

public abstract class SadMood extends Mood {
    @Override
    public String express() {
        return "Yes I am sad";
    }
    public SadMood(){
        super();
    }
    public SadMood(Date date){
        super(date);
    }
}
