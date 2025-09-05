package com.example.lonelytwitter;
import java.util.Date;

public abstract class HappyMood extends Mood {
    @Override
    public String express() {
        return "I am not happy";
    }
    public HappyMood(){
        super();
    }
    public HappyMood(Date date){
        super(date);
    }
}
