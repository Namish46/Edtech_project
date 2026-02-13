package com.edutech.Edutech_backend.dto;

public class OptionRequest {

    private Integer questionNumber;
    private String questionText;
    private String optionText;
    private boolean isCorrect;

    public Integer getQuestionNumber() { return questionNumber; }
    public String getQuestionText() { return questionText; }
    public String getOptionText() { return optionText; }
    public boolean isCorrect() { return isCorrect; }

    public void setQuestionNumber(Integer questionNumber) { this.questionNumber = questionNumber; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public void setOptionText(String optionText) { this.optionText = optionText; }
    public void setCorrect(boolean correct) { isCorrect = correct; }
}
