package com.example.midtermprepapp;

public class Lecture2Activity extends BaseLectureActivity {
    @Override
    protected int getLectureTopicsArrayId() {
        return R.array.lecture_2_topics;
    }
    @Override
    protected int getLectureNumber() { return 2; }
    @Override
    protected String getLectureName() { return "Development Environment & Dependencies"; }
}
