package com.example.midtermprepapp;

public class Lecture6Activity extends BaseLectureActivity {
    @Override
    protected int getLectureTopicsArrayId() {
        // This is L6, where some content was excluded, but the topics here are the *included* ones.
        return R.array.lecture_6_topics;
    }
    @Override
    protected int getLectureNumber() { return 6; }
    @Override
    protected String getLectureName() { return "Input Controls & Events (Focus on Core Controls)"; }
}
