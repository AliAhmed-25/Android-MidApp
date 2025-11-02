package com.example.midtermprepapp;

public class Lecture1Activity extends BaseLectureActivity {
    @Override
    protected int getLectureTopicsArrayId() {
        return R.array.lecture_1_topics;
    }
    @Override
    protected int getLectureNumber() { return 1; }
    @Override
    protected String getLectureName() { return "Android Platform & Building Blocks"; }
}
