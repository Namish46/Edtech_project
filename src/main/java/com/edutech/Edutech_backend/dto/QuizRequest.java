package com.edutech.Edutech_backend.dto;

import java.util.List;

public class QuizRequest {

    private String title;
    private String className;
    private List<OptionRequest> options;

    public String getTitle() { return title; }
    public String getClassName() { return className; }
    public List<OptionRequest> getOptions() { return options; }

    public void setTitle(String title) { this.title = title; }
    public void setClassName(String className) { this.className = className; }
    public void setOptions(List<OptionRequest> options) { this.options = options; }
}
