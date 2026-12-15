package com.azathorpe.cpr.window.panels;

import com.azathorpe.cpr.model.Question;
import com.intellij.ui.components.JBScrollPane;
import com.intellij.ui.components.JBTabbedPane;

import java.awt.*;

public class QuestionPane extends JBTabbedPane {
    protected Question question = null;


    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }
}
