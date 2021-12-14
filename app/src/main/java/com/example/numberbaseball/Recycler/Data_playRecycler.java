package com.example.numberbaseball.Recycler;

public class Data_playRecycler {

    private String tv_question;
    private String tv_result;


    public Data_playRecycler(String tv_question, String tv_result) {
        this.tv_question = tv_question;
        this.tv_result = tv_result;
    }



    public String getTv_question() {
        return tv_question;
    }

    public void setTv_question(String tv_question) {
        this.tv_question = tv_question;
    }

    public String getTv_result() {
        return tv_result;
    }

    public void setTv_result(String tv_result) {
        this.tv_result = tv_result;
    }


}
