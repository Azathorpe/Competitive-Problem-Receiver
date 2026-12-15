package com.azathorpe.cpr.window.panels;

import com.azathorpe.cpr.model.Question;
import com.azathorpe.cpr.model.TestCase;
import com.azathorpe.cpr.utils.PersistentStorage;
import com.intellij.ui.components.JBScrollPane;
import com.intellij.ui.components.JBTabbedPane;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;

public class QuestionPane extends JBTabbedPane {
    protected Question question = null;


    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public void saveTestCase(boolean save) {
        if(question == null)
            return;
        if (save) {
            question.setTests(
                    Arrays.stream(question.getTests())
                            .filter((e) -> !e.isWaitingDel())
                            .toArray(TestCase[]::new)
            );
        }
        PersistentStorage.createTestDataFile(question);
    }
}
